package dao;

import model.DonHang;
import model.NguoiDung;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonHangDAO {
    private Connection conn;

    public DonHangDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    // Tạo đơn hàng, trả về maDonHang
    public int create(DonHang dh) throws SQLException {
        String sql = "INSERT INTO DonHang (MaNguoiDung, TongTien, DiaChiGiao, TrangThai) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, dh.getNguoiDung().getMaNguoiDung());
            ps.setDouble(2, dh.getTongTien()); // nếu dùng BigDecimal -> setBigDecimal
            ps.setString(3, dh.getDiaChiGiao());
            ps.setString(4, dh.getTrangThai());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    // Lấy đơn hàng theo id
    public DonHang getById(int maDonHang) throws SQLException {
        String sql = "SELECT * FROM DonHang WHERE MaDonHang = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDonHang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    DonHang dh = new DonHang();
                    dh.setMaDonHang(rs.getInt("MaDonHang"));
                    NguoiDung nd = new NguoiDung();
                    nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                    dh.setNguoiDung(nd);
                    dh.setNgayDat(rs.getTimestamp("NgayDat"));
                    dh.setTongTien(rs.getDouble("TongTien")); // if BigDecimal change
                    dh.setTrangThai(rs.getString("TrangThai"));
                    dh.setDiaChiGiao(rs.getString("DiaChiGiao"));
                    return dh;
                }
            }
        }
        return null;
    }

    // Lấy danh sách đơn hàng của người dùng (simple)
    public List<DonHang> getByNguoiDung(int maNguoiDung) throws SQLException {
        String sql = "SELECT * FROM DonHang WHERE MaNguoiDung = ? ORDER BY NgayDat DESC";
        List<DonHang> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNguoiDung);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DonHang dh = new DonHang();
                    dh.setMaDonHang(rs.getInt("MaDonHang"));
                    NguoiDung nd = new NguoiDung();
                    nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                    dh.setNguoiDung(nd);
                    dh.setNgayDat(rs.getTimestamp("NgayDat"));
                    dh.setTongTien(rs.getDouble("TongTien"));
                    dh.setTrangThai(rs.getString("TrangThai"));
                    dh.setDiaChiGiao(rs.getString("DiaChiGiao"));
                    list.add(dh);
                }
            }
        }
        return list;
    }
}
