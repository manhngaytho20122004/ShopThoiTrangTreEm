package dao;

import model.*;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamChiTietDAO {
    private Connection conn;

    public SanPhamChiTietDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    // Lấy danh sách biến thể của sản phẩm (kèm thông tin màu + size + sản phẩm tối thiểu)
    public List<SanPhamChiTiet> getBySanPham(int maSanPham) throws SQLException {
        String sql = """
            SELECT sct.MaChiTiet, sct.MaSanPham, sct.MaMau, ms.TenMau,
                   sct.MaSize, sz.TenSize, sct.SoLuong
            FROM SanPham_ChiTiet sct
            LEFT JOIN MauSac ms ON sct.MaMau = ms.MaMau
            LEFT JOIN Size sz ON sct.MaSize = sz.MaSize
            WHERE sct.MaSanPham = ?
            """;
        List<SanPhamChiTiet> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSanPham);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SanPhamChiTiet ct = new SanPhamChiTiet();

                    ct.setMaChiTiet(rs.getInt("MaChiTiet"));

                    // set SanPham object (chỉ set id, có thể load đầy đủ bằng SanPhamDAO khi cần)
                    SanPham sp = new SanPham();
                    sp.setMaSanPham(rs.getInt("MaSanPham"));
                    ct.setSanPham(sp);

                    // MauSac object
                    MauSac mau = new MauSac();
                    mau.setMaMau(rs.getInt("MaMau"));
                    mau.setTenMau(rs.getString("TenMau"));
                    ct.setMauSac(mau);

                    // Size object
                    Size size = new Size();
                    size.setMaSize(rs.getInt("MaSize"));
                    size.setTenSize(rs.getString("TenSize"));
                    ct.setSize(size);

                    ct.setSoLuong(rs.getInt("SoLuong"));

                    list.add(ct);
                }
            }
        }
        return list;
    }

    public boolean insert(SanPhamChiTiet ct) throws SQLException {
        String sql = "INSERT INTO SanPham_ChiTiet (MaSanPham, MaMau, MaSize, SoLuong) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ct.getSanPham().getMaSanPham());
            ps.setInt(2, ct.getMauSac().getMaMau());
            ps.setInt(3, ct.getSize().getMaSize());
            ps.setInt(4, ct.getSoLuong());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSoLuong(int maChiTiet, int soLuong) throws SQLException {
        String sql = "UPDATE SanPham_ChiTiet SET SoLuong = ? WHERE MaChiTiet = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setInt(2, maChiTiet);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int maChiTiet) throws SQLException {
        String sql = "DELETE FROM SanPham_ChiTiet WHERE MaChiTiet = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maChiTiet);
            return ps.executeUpdate() > 0;
        }
    }
}
