/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.Khoa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


/**
 *
 * @author nguyentrunghieu
 */
public class KhoaDAO {
    public ArrayList<Khoa> layTatCa() throws Exception {
        ArrayList<Khoa> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT * FROM khoa ORDER BY ma_khoa";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery(); 
        while (rs.next()) {
            Khoa k = new Khoa();
            k.setMaKhoa(rs.getString("ma_khoa"));
            k.setTenKhoa(rs.getString("ten_khoa"));
            ds.add(k);
        }
        conn.close();
        return ds;
    }

    // Kiểm tra mã khoa đã có chưa
    public boolean checkKhoa (String maKhoa) throws Exception {
        boolean coRoi = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_khoa FROM khoa WHERE ma_khoa = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maKhoa);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            coRoi = true;
        }
        conn.close();
        return coRoi;
    }

    // Thêm khoa
    public void themKhoa(Khoa k) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO khoa(ma_khoa, ten_khoa) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, k.getMaKhoa());
        ps.setString(2, k.getTenKhoa());
        ps.executeUpdate(); 
        conn.close();
    }

    // Sửa tên khoa theo mã khoa
    public void suaKhoa(String maGoc, String maKhoa, String tenKhoa) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE khoa SET ma_khoa = ?, ten_khoa = ? WHERE ma_khoa = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maKhoa);
        ps.setString(2, tenKhoa);
        ps.setString(3, maGoc);
        int soDong = ps.executeUpdate();
        conn.close();
        if (soDong == 0) {
            throw new Exception("Mã khoa không tồn tại");
        }
    }

    // Xóa khoa theo mã khoa
    public void xoaKhoa(String maKhoa) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM khoa WHERE ma_khoa = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maKhoa);
        ps.executeUpdate();
        conn.close();
    }
}
