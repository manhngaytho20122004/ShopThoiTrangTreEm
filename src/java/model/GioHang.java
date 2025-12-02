/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author luong
 */
public class GioHang {
    private int maGioHang;
    private NguoiDung nguoiDung;

    public GioHang() {}

    public GioHang(int maGioHang, NguoiDung nguoiDung) {
        this.maGioHang = maGioHang;
        this.nguoiDung = nguoiDung;
    }

    public int getMaGioHang() { return maGioHang; }
    public void setMaGioHang(int maGioHang) { this.maGioHang = maGioHang; }

    public NguoiDung getNguoiDung() { return nguoiDung; }
    public void setNguoiDung(NguoiDung nguoiDung) { this.nguoiDung = nguoiDung; }
}
