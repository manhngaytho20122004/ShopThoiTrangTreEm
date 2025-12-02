/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author luong
 */
public class GioHangChiTiet {
    private GioHang gioHang;
    private SanPhamChiTiet sanPhamChiTiet;
    private int soLuong;

    public GioHangChiTiet() {}

    public GioHangChiTiet(GioHang gioHang, SanPhamChiTiet sanPhamChiTiet, int soLuong) {
        this.gioHang = gioHang;
        this.sanPhamChiTiet = sanPhamChiTiet;
        this.soLuong = soLuong;
    }

    public GioHang getGioHang() { return gioHang; }
    public void setGioHang(GioHang gioHang) { this.gioHang = gioHang; }

    public SanPhamChiTiet getSanPhamChiTiet() { return sanPhamChiTiet; }
    public void setSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) { this.sanPhamChiTiet = sanPhamChiTiet; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
}
