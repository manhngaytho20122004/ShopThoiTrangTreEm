package dao;

import model.*;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DanhGiaDAO {
    private Connection conn;

    public DanhGiaDAO() throws SQLException {
        this.conn = DBConnect.getConnection();
    }

    public List<DanhGia> getBySanPham(int maSanPham) throws SQLException {
        String sql = """
            SELECT dg.MaDanhGia, dg.MaNguoiDung, dg.MaSanPham, dg.Diem, dg.BinhLuan, dg.NgayDanhGia,
                   nd.HoTen
            FROM DanhGia dg
            JOIN NguoiDung nd ON dg.MaNguoiDung = nd.MaNguoiDung
            WHERE dg.MaSanPham = ?
            ORDER BY dg.NgayDanhGia DESC
            """;
        List<DanhGia> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSanPham);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DanhGia dg = new DanhGia();
                    dg.setMaDanhGia(rs.getInt("MaDanhGia"));

                    NguoiDung nd = new NguoiDung();
                    nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                    nd.setHoTen(rs.getString("HoTen"));
                    dg.setNguoiDung(nd);

                    SanPham sp = new SanPham();
                    sp.setMaSanPham(rs.getInt("MaSanPham"));
                    dg.setSanPham(sp);

                    dg.setDiem(rs.getInt("Diem"));
                    dg.setBinhLuan(rs.getString("BinhLuan"));
                    dg.setNgayDanhGia(rs.getTimestamp("NgayDanhGia"));

                    list.add(dg);
                }
            }
        }
        return list;
    }

    public boolean insert(DanhGia dg) throws SQLException {
        String sql = "INSERT INTO DanhGia (MaNguoiDung, MaSanPham, Diem, BinhLuan) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dg.getNguoiDung().getMaNguoiDung());
            ps.setInt(2, dg.getSanPham().getMaSanPham());
            ps.setInt(3, dg.getDiem());
            ps.setString(4, dg.getBinhLuan());
            return ps.executeUpdate() > 0;
        }
    }
}
