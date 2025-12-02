/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author luong
 */
public class NguoiDung {
    
     private int maNguoiDung;
    private TaiKhoan taiKhoan;
    private String hoTen;
    private String dienThoai;
    private String email;
    private String diaChi;
    public NguoiDung() {}

    public NguoiDung(int maNguoiDung, TaiKhoan taiKhoan, String hoTen, String dienThoai, String email, String diaChi) {
        this.maNguoiDung = maNguoiDung;
        this.taiKhoan = taiKhoan;
        this.hoTen = hoTen;
        this.dienThoai = dienThoai;
        this.email = email;
        this.diaChi = diaChi;
    }

    public int getMaNguoiDung() { return maNguoiDung; }
    
    public void setMaNguoiDung(int maNguoiDung) { this.maNguoiDung = maNguoiDung; }

    public TaiKhoan getTaiKhoan() { return taiKhoan; }
    
    public void setTaiKhoan(TaiKhoan taiKhoan) { this.taiKhoan = taiKhoan; }

    public String getHoTen() { return hoTen; }
    
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getDienThoai() { return dienThoai; }
    public void setDienThoai(String dienThoai) { this.dienThoai = dienThoai; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

}
