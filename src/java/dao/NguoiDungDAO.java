package dao;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnect;

public class NguoiDungDAO {

    public List<NguoiDung> getAll() {
        List<NguoiDung> list = new ArrayList<>();
        String sql = "SELECT * FROM NguoiDung";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NguoiDung nd = new NguoiDung();
                nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));

                // 🔹 Tạo đối tượng TaiKhoan và gán ID
                TaiKhoan tk = new TaiKhoan();
                tk.setMaTaiKhoan(rs.getInt("MaTaiKhoan"));
                nd.setTaiKhoan(tk);

                nd.setHoTen(rs.getString("HoTen"));
                nd.setDienThoai(rs.getString("DienThoai"));
                nd.setEmail(rs.getString("Email"));
                nd.setDiaChi(rs.getString("DiaChi"));

                list.add(nd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(NguoiDung nd) {
        String sql = "INSERT INTO NguoiDung (MaTaiKhoan, HoTen, DienThoai, Email, DiaChi) VALUES (?,?,?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 🔹 Lấy mã tài khoản từ object TaiKhoan
            ps.setInt(1, nd.getTaiKhoan().getMaTaiKhoan());
            ps.setString(2, nd.getHoTen());
            ps.setString(3, nd.getDienThoai());
            ps.setString(4, nd.getEmail());
            ps.setString(5, nd.getDiaChi());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(NguoiDung nd) {
        String sql = "UPDATE NguoiDung SET HoTen=?, DienThoai=?, Email=?, DiaChi=? WHERE MaNguoiDung=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nd.getHoTen());
            ps.setString(2, nd.getDienThoai());
            ps.setString(3, nd.getEmail());
            ps.setString(4, nd.getDiaChi());
            ps.setInt(5, nd.getMaNguoiDung());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM NguoiDung WHERE MaNguoiDung=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
