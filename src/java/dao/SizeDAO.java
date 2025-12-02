/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author luong
 */
import model.Size;
import java.sql.*;
import java.util.*;

public class SizeDAO {
    private Connection conn;

    public SizeDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Size> getAll() throws SQLException {
        List<Size> list = new ArrayList<>();
        String sql = "SELECT * FROM Size";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Size s = new Size();
            s.setMaSize(rs.getInt("MaSize"));
            s.setTenSize(rs.getString("TenSize"));
            list.add(s);
        }
        return list;
    }

    public Size getById(int id) throws SQLException {
        String sql = "SELECT * FROM Size WHERE MaSize = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Size s = new Size();
                s.setMaSize(rs.getInt("MaSize"));
                s.setTenSize(rs.getString("TenSize"));
                return s;
            }
        }
        return null;
    }
}
