/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author luong
 */
import model.MauSac;
import java.sql.*;
import java.util.*;

public class MauSacDAO {
    private Connection conn;

    public MauSacDAO(Connection conn) {
        this.conn = conn;
    }

    // Lấy toàn bộ màu sắc
    public List<MauSac> getAll() throws SQLException {
        List<MauSac> list = new ArrayList<>();
        String sql = "SELECT * FROM MauSac";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            MauSac m = new MauSac();
            m.setMaMau(rs.getInt("MaMau"));
            m.setTenMau(rs.getString("TenMau"));
            list.add(m);
        }
        return list;
    }

    // Lấy màu theo ID
    public MauSac getById(int id) throws SQLException {
        String sql = "SELECT * FROM MauSac WHERE MaMau = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                MauSac m = new MauSac();
                m.setMaMau(rs.getInt("MaMau"));
                m.setTenMau(rs.getString("TenMau"));
                return m;
            }
        }
        return null;
    }
}
