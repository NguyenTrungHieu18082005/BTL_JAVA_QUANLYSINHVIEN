/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.HocPhan;
/**
 *
 * @author nguyentrunghieu
 */
public class HocPhanDAO {
    // Lấy tất cả học phần kèm tên khoa
    public ArrayList<HocPhan> layTatCa() throws Exception {
        ArrayList<HocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT hp.ma_hp, hp.ten_hp, hp.so_tin_chi, hp.ma_khoa, k.ten_khoa "
                + "FROM hoc_phan hp JOIN khoa k ON hp.ma_khoa = k.ma_khoa "
                + "ORDER BY hp.ma_hp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            HocPhan hp = new HocPhan();
            hp.setMaHp(rs.getString("ma_hp"));
            hp.setTenHp(rs.getString("ten_hp"));
            hp.setSoTinChi(rs.getInt("so_tin_chi"));
            hp.setMaKhoa(rs.getString("ma_khoa"));
            hp.setTenKhoa(rs.getString("ten_khoa"));
            ds.add(hp);
        }
        conn.close();
        return ds;
    }

    // Tìm theo mã hoặc tên học phần, kết hợp lọc theo khoa
    public ArrayList<HocPhan> timKiem(String tuKhoa, String maKhoa) throws Exception {
        ArrayList<HocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT hp.ma_hp, hp.ten_hp, hp.so_tin_chi, hp.ma_khoa, k.ten_khoa "
                + "FROM hoc_phan hp JOIN khoa k ON hp.ma_khoa = k.ma_khoa "
                + "WHERE (hp.ma_hp LIKE ? OR hp.ten_hp LIKE ?) "
                + "AND (? = '' OR hp.ma_khoa = ?) "
                + "ORDER BY hp.ma_hp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + tuKhoa + "%");
        ps.setString(2, "%" + tuKhoa + "%");
        ps.setString(3, maKhoa);
        ps.setString(4, maKhoa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            HocPhan hp = new HocPhan();
            hp.setMaHp(rs.getString("ma_hp"));
            hp.setTenHp(rs.getString("ten_hp"));
            hp.setSoTinChi(rs.getInt("so_tin_chi"));
            hp.setMaKhoa(rs.getString("ma_khoa"));
            hp.setTenKhoa(rs.getString("ten_khoa"));
            ds.add(hp);
        }
        conn.close();
        return ds;
    }

    // Kiểm tra mã học phần đã có chưa
    public boolean daTonTai(String maHp) throws Exception {
        boolean coRoi = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_hp FROM hoc_phan WHERE ma_hp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maHp);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            coRoi = true;
        }
        conn.close();
        return coRoi;
    }

    // Thêm học phần
    public void them(HocPhan hp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO hoc_phan(ma_hp, ten_hp, so_tin_chi, ma_khoa) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, hp.getMaHp());
        ps.setString(2, hp.getTenHp());
        ps.setInt(3, hp.getSoTinChi());
        ps.setString(4, hp.getMaKhoa());
        ps.executeUpdate();
        conn.close();
    }

    // Sửa tên, số tín chỉ, khoa theo mã học phần
    public void sua(HocPhan hp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE hoc_phan SET ten_hp = ?, so_tin_chi = ?, ma_khoa = ? WHERE ma_hp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, hp.getTenHp());
        ps.setInt(2, hp.getSoTinChi());
        ps.setString(3, hp.getMaKhoa());
        ps.setString(4, hp.getMaHp());
        ps.executeUpdate();
        conn.close();
    }

    // Xóa học phần theo mã
    public void xoa(String maHp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM hoc_phan WHERE ma_hp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maHp);
        ps.executeUpdate();
        conn.close();
    }
    
        // Lấy học phần thuộc 1 khoa (màn đăng ký của sinh viên)
    public ArrayList<HocPhan> layTheoKhoa(String maKhoa) throws Exception {
        ArrayList<HocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_hp, ten_hp, so_tin_chi, ma_khoa FROM hoc_phan WHERE ma_khoa = ? ORDER BY ma_hp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maKhoa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            HocPhan hp = new HocPhan();
            hp.setMaHp(rs.getString("ma_hp"));
            hp.setTenHp(rs.getString("ten_hp"));
            hp.setSoTinChi(rs.getInt("so_tin_chi"));
            hp.setMaKhoa(rs.getString("ma_khoa"));
            ds.add(hp);
        }
        conn.close();
        return ds;
    }
}
