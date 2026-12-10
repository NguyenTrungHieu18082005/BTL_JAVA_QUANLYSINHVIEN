/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.model;

/**
 *
 * @author nguyentrunghieu
 */

public class TaiKhoan {
    private int id;
    private  String maGv;
    private String hoTen;
    private String email;
    private String matKhau;

    public TaiKhoan() {
    }

    public TaiKhoan(int id, String maGv , String hoTen, String email, String matKhau) {
        this.id = id;
        this.maGv = maGv;
        this.hoTen = hoTen;
        this.email = email;
        this.matKhau = matKhau;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }
    
    public String getMaGv() {
        return maGv;
    }

    public void setMaGv(String maGv) {
        this.maGv = maGv;
    }
}