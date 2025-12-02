/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Timestamp;
/**
 *
 * @author luong
 */
public class DanhGia {
    private int maDanhGia;
    private NguoiDung nguoiDung;
    private SanPham sanPham;
    private int diem;
    private String binhLuan;
    private Timestamp ngayDanhGia;

    public DanhGia() {}

    public DanhGia(int maDanhGia, NguoiDung nguoiDung, SanPham sanPham, int diem, String binhLuan, Timestamp ngayDanhGia) {
        this.maDanhGia = maDanhGia;
        this.nguoiDung = nguoiDung;
        this.sanPham = sanPham;
        this.diem = diem;
        this.binhLuan = binhLuan;
        this.ngayDanhGia = ngayDanhGia;
    }

    public int getMaDanhGia() { return maDanhGia; }
    public void setMaDanhGia(int maDanhGia) { this.maDanhGia = maDanhGia; }

    public NguoiDung getNguoiDung() { return nguoiDung; }
    public void setNguoiDung(NguoiDung nguoiDung) { this.nguoiDung = nguoiDung; }

    public SanPham getSanPham() { return sanPham; }
    public void setSanPham(SanPham sanPham) { this.sanPham = sanPham; }

    public int getDiem() { return diem; }
    public void setDiem(int diem) { this.diem = diem; }

    public String getBinhLuan() { return binhLuan; }
    public void setBinhLuan(String binhLuan) { this.binhLuan = binhLuan; }

    public Timestamp getNgayDanhGia() { return ngayDanhGia; }
    public void setNgayDanhGia(Timestamp ngayDanhGia) { this.ngayDanhGia = ngayDanhGia; }
}
