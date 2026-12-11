/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.model;

/**
 *
 * @author nguyentrunghieu
 */
public class HocPhan {
    private String maHp;
    private String tenHp;
    private int soTinChi;
    private String maKhoa;
    private String tenKhoa; // lấy từ bảng khoa (JOIN)

    public HocPhan() {
    }

    public HocPhan(String maHp, String tenHp, int soTinChi, String maKhoa) {
        this.maHp = maHp;
        this.tenHp = tenHp;
        this.soTinChi = soTinChi;
        this.maKhoa = maKhoa;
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

    public String getMaKhoa() {
        return maKhoa;
    }

    public void setMaKhoa(String maKhoa) {
        this.maKhoa = maKhoa;
    }

    public String getTenKhoa() {
        return tenKhoa;
    }

    public void setTenKhoa(String tenKhoa) {
        this.tenKhoa = tenKhoa;
    }
}
