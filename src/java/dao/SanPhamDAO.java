package dao;

import model.*;
import java.sql.*;
import java.util.*;

public class SanPhamDAO {
    private Connection conn;

    public SanPhamDAO(Connection conn) {
        this.conn = conn;
    }

    // Thêm sản phẩm
    public boolean insert(SanPham sp) throws SQLException {
        String sql = "INSERT INTO SanPham (MaDanhMuc, TenSanPham, MoTa, Gia, HinhAnh) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sp.getDanhMuc().getMaDanhMuc());
            ps.setString(2, sp.getTenSanPham());
            ps.setString(3, sp.getMoTa());
            ps.setDouble(4, sp.getGia());
            ps.setString(5, sp.getHinhAnh());
            return ps.executeUpdate() > 0;
        }
    }

    // Lấy sản phẩm theo ID
    public SanPham getById(int id) throws SQLException {
        String sql = "SELECT * FROM SanPham WHERE MaSanPham = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSanPham(rs.getInt("MaSanPham"));
                sp.setTenSanPham(rs.getString("TenSanPham"));
                sp.setMoTa(rs.getString("MoTa"));
                sp.setGia(rs.getDouble("Gia"));
                sp.setHinhAnh(rs.getString("HinhAnh"));
                return sp;
            }
        }
        return null;
    }

    // Lấy tất cả sản phẩm (có join danh mục)
    public List<SanPham> getAll() throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = """
            SELECT sp.*, dm.TenDanhMuc 
            FROM SanPham sp 
            LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc
        """;
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            SanPham sp = new SanPham();
            sp.setMaSanPham(rs.getInt("MaSanPham"));
            sp.setTenSanPham(rs.getString("TenSanPham"));
            sp.setMoTa(rs.getString("MoTa"));
            sp.setGia(rs.getDouble("Gia"));
            sp.setHinhAnh(rs.getString("HinhAnh"));

            DanhMuc dm = new DanhMuc();
            dm.setMaDanhMuc(rs.getInt("MaDanhMuc"));
            dm.setTenDanhMuc(rs.getString("TenDanhMuc"));
            sp.setDanhMuc(dm);

            list.add(sp);
        }
        return list;
    }

    // Phân trang sản phẩm
    public List<SanPham> getByPage(int offset, int limit) throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = """
            SELECT sp.*, dm.TenDanhMuc 
            FROM SanPham sp 
            LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc
            LIMIT ?, ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, offset);
            ps.setInt(2, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSanPham(rs.getInt("MaSanPham"));
                sp.setTenSanPham(rs.getString("TenSanPham"));
                sp.setMoTa(rs.getString("MoTa"));
                sp.setGia(rs.getDouble("Gia"));
                sp.setHinhAnh(rs.getString("HinhAnh"));

                DanhMuc dm = new DanhMuc();
                dm.setMaDanhMuc(rs.getInt("MaDanhMuc"));
                dm.setTenDanhMuc(rs.getString("TenDanhMuc"));
                sp.setDanhMuc(dm);

                list.add(sp);
            }
        }
        return list;
    }

    // Tìm kiếm theo tên
    public List<SanPham> searchByName(String keyword) throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = """
            SELECT sp.*, dm.TenDanhMuc 
            FROM SanPham sp 
            LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc
            WHERE sp.TenSanPham LIKE ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSanPham(rs.getInt("MaSanPham"));
                sp.setTenSanPham(rs.getString("TenSanPham"));
                sp.setMoTa(rs.getString("MoTa"));
                sp.setGia(rs.getDouble("Gia"));
                sp.setHinhAnh(rs.getString("HinhAnh"));

                DanhMuc dm = new DanhMuc();
                dm.setMaDanhMuc(rs.getInt("MaDanhMuc"));
                dm.setTenDanhMuc(rs.getString("TenDanhMuc"));
                sp.setDanhMuc(dm);

                list.add(sp);
            }
        }
        return list;
    }

    // Đếm tổng số sản phẩm (phục vụ phân trang)
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM SanPham";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        return rs.next() ? rs.getInt(1) : 0;
    }
}
