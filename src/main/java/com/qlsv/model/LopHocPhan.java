/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.model;

/**
 *
 * @author nguyentrunghieu
 */
public class LopHocPhan {
    private String maLhp;
    private String tenLhp;
    private String maHp;
    private String tenHp;    // lấy từ bảng hoc_phan (JOIN)
    private String tenGv;
    private String thoiGianHoc; // ghi tay: Thứ 2, Thứ 4
    private int siSoToiDa;
    private int daDangKy;    // đếm từ bảng dang_ky
    private int soTinChi;    // lấy từ bảng hoc_phan (JOIN), dùng ở màn đăng ký của SV

    public LopHocPhan() {
    }

    public LopHocPhan(String maLhp, String tenLhp, String maHp, String tenGv, String thoiGianHoc, int siSoToiDa) {
        this.maLhp = maLhp;
        this.tenLhp = tenLhp;
        this.maHp = maHp;
        this.tenGv = tenGv;
        this.thoiGianHoc = thoiGianHoc;
        this.siSoToiDa = siSoToiDa;
    }

    public String getMaLhp() {
        return maLhp;
    }

    public void setMaLhp(String maLhp) {
        this.maLhp = maLhp;
    }

    public String getTenLhp() {
        return tenLhp;
    }

    public void setTenLhp(String tenLhp) {
        this.tenLhp = tenLhp;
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

    public String getTenGv() {
        return tenGv;
    }

    public void setTenGv(String tenGv) {
        this.tenGv = tenGv;
    }

    public String getThoiGianHoc() {
        return thoiGianHoc;
    }

    public void setThoiGianHoc(String thoiGianHoc) {
        this.thoiGianHoc = thoiGianHoc;
    }

    public int getSiSoToiDa() {
        return siSoToiDa;
    }

    public void setSiSoToiDa(int siSoToiDa) {
        this.siSoToiDa = siSoToiDa;
    }

    public int getDaDangKy() {
        return daDangKy;
    }

    public void setDaDangKy(int daDangKy) {
        this.daDangKy = daDangKy;
    }
    
    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }
}
