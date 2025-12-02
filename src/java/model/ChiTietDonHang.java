/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author luong
 */
public class ChiTietDonHang {
    private int maChiTietDon;
    private DonHang donHang;
    private SanPhamChiTiet sanPhamChiTiet;
    private int soLuong;
    private double donGia;

    public ChiTietDonHang() {}

    public ChiTietDonHang(int maChiTietDon, DonHang donHang, SanPhamChiTiet sanPhamChiTiet, int soLuong, double donGia) {
        this.maChiTietDon = maChiTietDon;
        this.donHang = donHang;
        this.sanPhamChiTiet = sanPhamChiTiet;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public int getMaChiTietDon() { return maChiTietDon; }
    
    public void setMaChiTietDon(int maChiTietDon) { this.maChiTietDon = maChiTietDon; }

    public DonHang getDonHang() { return donHang; }
    
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }

    public SanPhamChiTiet getSanPhamChiTiet() { return sanPhamChiTiet; }
    
    public void setSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) { this.sanPhamChiTiet = sanPhamChiTiet; }

    public int getSoLuong() { return soLuong; }
    
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
