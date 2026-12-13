/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.model;

/**
 *
 * @author nguyentrunghieu
 */
public class DangKy {
    private int id;
    private String maSv;
    private String maLhp;
    private String maHp;
    private String tenHp;       // lấy từ bảng hoc_phan (JOIN)
    private int soTinChi;       // lấy từ bảng hoc_phan (JOIN)
    private String thoiGianDk;  // dạng 2026-12-12 16:30:05
    private int conLai;         // số giây còn được hủy (<= 0 là hết hạn hủy)
    // Điểm để kiểu String: chưa có điểm thì là null, bảng hiện ô trống
    private String diemCc;
    private String diemGk;
    private String diemCk;
    private String diemTongKet;
    private String diemHe4;
    
    private String hoTen;           // tên sinh viên, lấy từ bảng sinh_vien (JOIN)
    private String nguoiCapNhat;    // mã GV nhập/sửa điểm gần nhất
    private String tenNguoiCapNhat; // tên GV đó, lấy từ bảng tai_khoan (JOIN)
    private String ngayCapNhat;     // dạng 2026-12-05 10:00

    public DangKy() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaSv() {
        return maSv;
    }

    public void setMaSv(String maSv) {
        this.maSv = maSv;
    }

    public String getMaLhp() {
        return maLhp;
    }

    public void setMaLhp(String maLhp) {
        this.maLhp = maLhp;
    }

    public String getMaHp() {
        return maHp;
    }

    public void setMaHp(String maHp) {
        this.maHp = maHp;
    }

    public String getTenHp() {
        return tenHp;
    }

    public void setTenHp(String tenHp) {
        this.tenHp = tenHp;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public String getThoiGianDk() {
        return thoiGianDk;
    }

    public void setThoiGianDk(String thoiGianDk) {
        this.thoiGianDk = thoiGianDk;
    }

    public int getConLai() {
        return conLai;
    }

    public void setConLai(int conLai) {
        this.conLai = conLai;
    }

    public String getDiemCc() {
        return diemCc;
    }

    public void setDiemCc(String diemCc) {
        this.diemCc = diemCc;
    }

    public String getDiemGk() {
        return diemGk;
    }

    public void setDiemGk(String diemGk) {
        this.diemGk = diemGk;
    }

    public String getDiemCk() {
        return diemCk;
    }

    public void setDiemCk(String diemCk) {
        this.diemCk = diemCk;
    }

    public String getDiemTongKet() {
        return diemTongKet;
    }

    public void setDiemTongKet(String diemTongKet) {
        this.diemTongKet = diemTongKet;
    }

    public String getDiemHe4() {
        return diemHe4;
    }

    public void setDiemHe4(String diemHe4) {
        this.diemHe4 = diemHe4;
    }
    
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNguoiCapNhat() {
        return nguoiCapNhat;
    }

    public void setNguoiCapNhat(String nguoiCapNhat) {
        this.nguoiCapNhat = nguoiCapNhat;
    }

    public String getTenNguoiCapNhat() {
        return tenNguoiCapNhat;
    }

    public void setTenNguoiCapNhat(String tenNguoiCapNhat) {
        this.tenNguoiCapNhat = tenNguoiCapNhat;
    }

    public String getNgayCapNhat() {
        return ngayCapNhat;
    }

    public void setNgayCapNhat(String ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }
}
