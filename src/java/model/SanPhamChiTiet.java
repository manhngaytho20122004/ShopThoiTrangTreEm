/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author luong
 */
public class SanPhamChiTiet 
{
     private int maChiTiet;
    private SanPham sanPham;
    private MauSac mauSac;
    private Size size;
    private int soLuong;

    public SanPhamChiTiet() {}

    public SanPhamChiTiet(int maChiTiet, SanPham sanPham, MauSac mauSac, Size size, int soLuong) {
        this.maChiTiet = maChiTiet;
        this.sanPham = sanPham;
        this.mauSac = mauSac;
        this.size = size;
        this.soLuong = soLuong;
    }

    public int getMaChiTiet() { return maChiTiet; }
    
    public void setMaChiTiet(int maChiTiet) { this.maChiTiet = maChiTiet; }

    public SanPham getSanPham() { return sanPham; }
    
    public void setSanPham(SanPham sanPham) { this.sanPham = sanPham; }

    public MauSac getMauSac() { return mauSac; }
    
    public void setMauSac(MauSac mauSac) { this.mauSac = mauSac; }

    public Size getSize() { return size; }
    
    public void setSize(Size size) { this.size = size; }

    public int getSoLuong() { return soLuong; }
    
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
}
