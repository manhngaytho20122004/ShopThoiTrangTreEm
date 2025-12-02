package dao;

import model.GioHang;
import model.NguoiDung;
import util.DBConnect;

import java.sql.*;

public class GioHangDAO {
    private Connection conn;

    public GioHangDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    // Lấy giỏ hàng theo người dùng; nếu chưa có thì tạo và trả về object GioHang (có NguoiDung chỉ chứa id)
    public GioHang getOrCreateByNguoiDung(int maNguoiDung) throws SQLException {
        String sql = "SELECT MaGioHang, MaNguoiDung FROM GioHang WHERE MaNguoiDung = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNguoiDung);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    GioHang gh = new GioHang();
                    gh.setMaGioHang(rs.getInt("MaGioHang"));
                    NguoiDung nd = new NguoiDung();
                    nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                    gh.setNguoiDung(nd);
                    return gh;
                }
            }
        }

        // Nếu chưa có -> tạo mới
        String insert = "INSERT INTO GioHang (MaNguoiDung) VALUES (?)";
        try (PreparedStatement ps2 = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {
            ps2.setInt(1, maNguoiDung);
            int affected = ps2.executeUpdate();
            if (affected > 0) {
                try (ResultSet keys = ps2.getGeneratedKeys()) {
                    if (keys.next()) {
                        GioHang gh = new GioHang();
                        gh.setMaGioHang(keys.getInt(1));
                        NguoiDung nd = new NguoiDung();
                        nd.setMaNguoiDung(maNguoiDung);
                        gh.setNguoiDung(nd);
                        return gh;
                    }
                }
            }
        }
        return null;
    }

    // Lấy GioHang theo id
    public GioHang getById(int maGioHang) throws SQLException {
        String sql = "SELECT MaGioHang, MaNguoiDung FROM GioHang WHERE MaGioHang = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGioHang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    GioHang gh = new GioHang();
                    gh.setMaGioHang(rs.getInt("MaGioHang"));
                    NguoiDung nd = new NguoiDung();
                    nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                    gh.setNguoiDung(nd);
                    return gh;
                }
            }
        }
        return null;
    }

    public boolean delete(int maGioHang) throws SQLException {
        String sql = "DELETE FROM GioHang WHERE MaGioHang = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGioHang);
            return ps.executeUpdate() > 0;
        }
    }
}
