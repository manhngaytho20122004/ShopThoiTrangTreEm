package dao;

import model.*;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GioHangChiTietDAO {
    private Connection conn;

    public GioHangChiTietDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    // Lấy các mục trong giỏ hàng (kèm thông tin sản phẩm cơ bản và biến thể)
    public List<GioHangChiTiet> getByGioHang(int maGioHang) throws SQLException {
        String sql = """
            SELECT gct.MaGioHang, gct.MaChiTiet, gct.SoLuong,
                   sct.MaSanPham, sp.TenSanPham, sp.Gia, sp.HinhAnh,
                   sct.MaMau, ms.TenMau, sct.MaSize, sz.TenSize
            FROM GioHang_ChiTiet gct
            JOIN SanPham_ChiTiet sct ON gct.MaChiTiet = sct.MaChiTiet
            JOIN SanPham sp ON sct.MaSanPham = sp.MaSanPham
            LEFT JOIN MauSac ms ON sct.MaMau = ms.MaMau
            LEFT JOIN Size sz ON sct.MaSize = sz.MaSize
            WHERE gct.MaGioHang = ?
            """;
        List<GioHangChiTiet> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGioHang);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    GioHangChiTiet gct = new GioHangChiTiet();

                    GioHang gh = new GioHang();
                    gh.setMaGioHang(rs.getInt("MaGioHang"));
                    gct.setGioHang(gh);

                    // SanPhamChiTiet object (set MaChiTiet + nested sanpham + mau + size)
                    SanPhamChiTiet sct = new SanPhamChiTiet();
                    sct.setMaChiTiet(rs.getInt("MaChiTiet"));

                    SanPham sp = new SanPham();
                    sp.setMaSanPham(rs.getInt("MaSanPham"));
                    sp.setTenSanPham(rs.getString("TenSanPham"));

                    // Giá: nếu model dùng BigDecimal thì đổi sang rs.getBigDecimal
                    try {
                        sp.setGia(rs.getDouble("Gia")); // nếu model.gia là double
                    } catch (Exception ex) {
                        // ignore; nếu dùng BigDecimal, hãy thay đổi ở đây
                    }
                    sp.setHinhAnh(rs.getString("HinhAnh"));
                    sct.setSanPham(sp);

                    MauSac mau = new MauSac();
                    mau.setMaMau(rs.getInt("MaMau"));
                    mau.setTenMau(rs.getString("TenMau"));
                    sct.setMauSac(mau);

                    Size size = new Size();
                    size.setMaSize(rs.getInt("MaSize"));
                    size.setTenSize(rs.getString("TenSize"));
                    sct.setSize(size);

                    gct.setSanPhamChiTiet(sct);
                    gct.setSoLuong(rs.getInt("SoLuong"));
                    list.add(gct);
                }
            }
        }
        return list;
    }

    // Thêm hoặc tăng số lượng item trong giỏ
    public boolean addOrUpdate(int maGioHang, int maChiTiet, int soLuong) throws SQLException {
        String check = "SELECT SoLuong FROM GioHang_ChiTiet WHERE MaGioHang = ? AND MaChiTiet = ?";
        try (PreparedStatement ps = conn.prepareStatement(check)) {
            ps.setInt(1, maGioHang);
            ps.setInt(2, maChiTiet);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String update = "UPDATE GioHang_ChiTiet SET SoLuong = SoLuong + ? WHERE MaGioHang = ? AND MaChiTiet = ?";
                    try (PreparedStatement ps2 = conn.prepareStatement(update)) {
                        ps2.setInt(1, soLuong);
                        ps2.setInt(2, maGioHang);
                        ps2.setInt(3, maChiTiet);
                        return ps2.executeUpdate() > 0;
                    }
                } else {
                    String insert = "INSERT INTO GioHang_ChiTiet (MaGioHang, MaChiTiet, SoLuong) VALUES (?, ?, ?)";
                    try (PreparedStatement ps3 = conn.prepareStatement(insert)) {
                        ps3.setInt(1, maGioHang);
                        ps3.setInt(2, maChiTiet);
                        ps3.setInt(3, soLuong);
                        return ps3.executeUpdate() > 0;
                    }
                }
            }
        }
    }

    public boolean remove(int maGioHang, int maChiTiet) throws SQLException {
        String sql = "DELETE FROM GioHang_ChiTiet WHERE MaGioHang = ? AND MaChiTiet = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGioHang);
            ps.setInt(2, maChiTiet);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateQuantity(int maGioHang, int maChiTiet, int soLuong) throws SQLException {
        String sql = "UPDATE GioHang_ChiTiet SET SoLuong = ? WHERE MaGioHang = ? AND MaChiTiet = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setInt(2, maGioHang);
            ps.setInt(3, maChiTiet);
            return ps.executeUpdate() > 0;
        }
    }
}
