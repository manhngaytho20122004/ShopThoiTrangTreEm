package dao;

import model.*;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChiTietDonHangDAO {
    private Connection conn;

    public ChiTietDonHangDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    public boolean insert(ChiTietDonHang ct) throws SQLException {
        String sql = "INSERT INTO ChiTietDonHang (MaDonHang, MaChiTiet, SoLuong, DonGia) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ct.getDonHang().getMaDonHang());
            ps.setInt(2, ct.getSanPhamChiTiet().getMaChiTiet());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia()); // nếu donGia BigDecimal -> setBigDecimal
            return ps.executeUpdate() > 0;
        }
    }

    public List<ChiTietDonHang> getByDonHang(int maDonHang) throws SQLException {
        String sql = """
            SELECT ctdh.*, spt.MaSanPham, sp.TenSanPham, ms.TenMau, sz.TenSize
            FROM ChiTietDonHang ctdh
            JOIN SanPham_ChiTiet spt ON ctdh.MaChiTiet = spt.MaChiTiet
            JOIN SanPham sp ON spt.MaSanPham = sp.MaSanPham
            LEFT JOIN MauSac ms ON spt.MaMau = ms.MaMau
            LEFT JOIN Size sz ON spt.MaSize = sz.MaSize
            WHERE ctdh.MaDonHang = ?
            """;
        List<ChiTietDonHang> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDonHang);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ChiTietDonHang ct = new ChiTietDonHang();
                    ct.setMaChiTietDon(rs.getInt("MaChiTietDon"));

                    DonHang dh = new DonHang();
                    dh.setMaDonHang(rs.getInt("MaDonHang"));
                    ct.setDonHang(dh);

                    SanPhamChiTiet sct = new SanPhamChiTiet();
                    sct.setMaChiTiet(rs.getInt("MaChiTiet"));
                    SanPham sp = new SanPham();
                    sp.setMaSanPham(rs.getInt("MaSanPham"));
                    sp.setTenSanPham(rs.getString("TenSanPham"));
                    sct.setSanPham(sp);

                    MauSac mau = new MauSac();
                    mau.setTenMau(rs.getString("TenMau"));
                    sct.setMauSac(mau);

                    Size size = new Size();
                    size.setTenSize(rs.getString("TenSize"));
                    sct.setSize(size);

                    ct.setSanPhamChiTiet(sct);
                    ct.setSoLuong(rs.getInt("SoLuong"));
                    ct.setDonGia(rs.getDouble("DonGia"));
                    list.add(ct);
                }
            }
        }
        return list;
    }
}
