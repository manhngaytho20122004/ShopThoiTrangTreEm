/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import util.DBConnect;
import java.sql.Connection;
/**
 *
 * @author luong
 */
public class TestConnection {
    public static void main(String[] args) {
        try (Connection conn = DBConnect.getConnection()) {
            if (conn != null) {
                System.out.println("Kết nối MySQL thành công!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
