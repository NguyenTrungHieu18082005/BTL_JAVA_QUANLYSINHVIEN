/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.Lop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class LopDAO {
    // Lấy tất cả lớp kèm tên khoa (JOIN bảng khoa)
    public ArrayList<Lop> layTatCa() throws Exception {
        ArrayList<Lop> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT l.ma_lop, l.ten_lop, l.ma_khoa, k.ten_khoa, l.si_so "
                + "FROM lop l JOIN khoa k ON l.ma_khoa = k.ma_khoa "
                + "ORDER BY l.ma_lop";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Lop l = new Lop();
            l.setMaLop(rs.getString("ma_lop"));
            l.setTenLop(rs.getString("ten_lop"));
            l.setMaKhoa(rs.getString("ma_khoa"));
            l.setTenKhoa(rs.getString("ten_khoa"));
            l.setSiSo(rs.getInt("si_so"));
            ds.add(l);
        }
        conn.close();
        return ds;
    }
    
    
    // Lấy các lớp thuộc 1 khoa (dùng cho combobox lớp ở màn Sinh viên)
    public ArrayList<Lop> layTheoKhoa(String maKhoa) throws Exception {
        ArrayList<Lop> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_lop, ten_lop, ma_khoa, si_so FROM lop WHERE ma_khoa = ? ORDER BY ma_lop";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maKhoa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Lop l = new Lop();
            l.setMaLop(rs.getString("ma_lop"));
            l.setTenLop(rs.getString("ten_lop"));
            l.setMaKhoa(rs.getString("ma_khoa"));
            l.setSiSo(rs.getInt("si_so"));
            ds.add(l);
        }
        conn.close();
        return ds;
    }

    // Kiểm tra mã lớp đã có chưa
    public boolean daTonTai(String maLop) throws Exception {
        boolean coRoi = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_lop FROM lop WHERE ma_lop = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maLop);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            coRoi = true;
        }
        conn.close();
        return coRoi;
    }

    // Thêm lớp
    public void them(Lop l) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO lop(ma_lop, ten_lop, ma_khoa, si_so) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, l.getMaLop());
        ps.setString(2, l.getTenLop());
        ps.setString(3, l.getMaKhoa());
        ps.setInt(4, l.getSiSo());
        ps.executeUpdate();
        conn.close();
    }

    // Sửa tên lớp, khoa, sĩ số theo mã lớp
    public void sua(Lop l) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE lop SET ten_lop = ?, ma_khoa = ?, si_so = ? WHERE ma_lop = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, l.getTenLop());
        ps.setString(2, l.getMaKhoa());
        ps.setInt(3, l.getSiSo());
        ps.setString(4, l.getMaLop());
        ps.executeUpdate();
        conn.close();
    }

    // Xóa lớp theo mã lớp
    public void xoa(String maLop) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM lop WHERE ma_lop = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maLop);
        ps.executeUpdate();
        conn.close();
    }
}
