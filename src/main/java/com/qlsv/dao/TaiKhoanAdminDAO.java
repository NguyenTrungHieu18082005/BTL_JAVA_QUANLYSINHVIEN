/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.TaiKhoan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author nguyentrunghieu
 */
public class TaiKhoanAdminDAO {
    // Kiểm tra tài khoản, đúng thì trả về TaiKhoan, sai thì trả về null
//    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) throws Exception {
//        TaiKhoan tk = null;
//        Connection conn = DatabaseConnection.getConnection();
//        String sql = "SELECT * FROM tai_khoan WHERE emai = ? AND mat_khau = SHA2(?, 256)";
//        PreparedStatement ps = conn.prepareStatement(sql);
//        ps.setString(1, tenDangNhap);
//        ps.setString(2, matKhau);
//        ResultSet rs = ps.executeQuery();
//        if (rs.next()) {
//            tk = new TaiKhoan();
//            tk.setId(rs.getInt("id"));
//            tk.setTenDangNhap(rs.getString("ten_dang_nhap"));
//            tk.setHoTen(rs.getString("ho_ten"));
//        }
//        conn.close();
//        return tk;
//    }
//    
     // Kiểm tra email đã có trong CSDL chưa
    public boolean kiemTraEmail(String email) throws Exception {
        boolean tonTai = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT id FROM tai_khoan WHERE email = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            tonTai = true;
        }
        conn.close();
        return tonTai;
    }
     // Kiểm tra  đã có trong CSDL chưa
    public boolean kiemTraMaGv(String maGv) throws Exception {
        boolean tonTai = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT id FROM tai_khoan WHERE ma_gv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maGv);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            tonTai = true;
        }
        conn.close();
        return tonTai;
    }

    // Thêm tài khoản mới, mật khẩu được MySQL mã hóa bằng SHA2
    public void them(TaiKhoan tk) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO tai_khoan(ma_gv, ho_ten, email, mat_khau) VALUES (?, ?, ?, SHA2(?, 256))";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, tk.getMaGv());
        ps.setString(2, tk.getHoTen());
        ps.setString(3, tk.getEmail());
        ps.setString(4, tk.getMatKhau());
        ps.executeUpdate();
        conn.close();
    }
    
    public TaiKhoan dangNhap(String email, String maGv, String matKhau) throws Exception {
        TaiKhoan tk = null;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT * FROM tai_khoan WHERE email = ? AND ma_gv = ? AND mat_khau = SHA2(?, 256)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email); //Đưa giá trị người dùng nhập vào câu SQL
        ps.setString(2, maGv);
        ps.setString(3, matKhau);
        ResultSet rs = ps.executeQuery(); //ResultSet, các dòng tìm được
        if (rs.next()) {
            tk = new TaiKhoan();
            tk.setId(rs.getInt("id")); //Lấy dữ liệu ra từ dòng MySQL tìm được
            tk.setMaGv(rs.getString("ma_gv"));
            tk.setHoTen(rs.getString("ho_ten"));
            tk.setEmail(rs.getString("email"));
        }
        conn.close();
        return tk; //Tra du lieu tim duoc trong mysql ra
    }
    
    
}
