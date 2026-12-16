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
import com.qlsv.model.LopHocPhan;

/**
 *
 * @author nguyentrunghieu
 */
public class LopHocPhanDAO {
    // Lấy tất cả lớp học phần kèm tên học phần và số SV đã đăng ký
    public ArrayList<LopHocPhan> layTatCa() throws Exception {
        ArrayList<LopHocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, lhp.ten_gv, lhp.thoi_gian_hoc, lhp.si_so_toi_da, "
                + "COUNT(dk.id) AS da_dang_ky "
                + "FROM lop_hoc_phan lhp "
                + "JOIN hoc_phan hp ON lhp.ma_hp = hp.ma_hp "
                + "LEFT JOIN dang_ky dk ON dk.ma_lhp = lhp.ma_lhp "
                + "GROUP BY lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, lhp.ten_gv, lhp.thoi_gian_hoc, lhp.si_so_toi_da "
                + "ORDER BY lhp.ma_lhp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            LopHocPhan l = new LopHocPhan();
            l.setMaLhp(rs.getString("ma_lhp"));
            l.setTenLhp(rs.getString("ten_lhp"));
            l.setMaHp(rs.getString("ma_hp"));
            l.setTenHp(rs.getString("ten_hp"));
            l.setTenGv(rs.getString("ten_gv"));
            l.setThoiGianHoc(rs.getString("thoi_gian_hoc"));
            l.setSiSoToiDa(rs.getInt("si_so_toi_da"));
            l.setDaDangKy(rs.getInt("da_dang_ky"));
            ds.add(l);
        }
        conn.close();
        return ds;
    }

    // Tìm theo mã lớp, tên lớp hoặc giảng viên, kết hợp lọc theo học phần
    public ArrayList<LopHocPhan> timKiem(String tuKhoa, String maHp) throws Exception {
        ArrayList<LopHocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, lhp.ten_gv, lhp.thoi_gian_hoc, lhp.si_so_toi_da, "
                + "COUNT(dk.id) AS da_dang_ky "
                + "FROM lop_hoc_phan lhp "
                + "JOIN hoc_phan hp ON lhp.ma_hp = hp.ma_hp "
                + "LEFT JOIN dang_ky dk ON dk.ma_lhp = lhp.ma_lhp "
                + "WHERE (lhp.ma_lhp LIKE ? OR lhp.ten_lhp LIKE ? OR lhp.ten_gv LIKE ?) "
                + "AND (? = '' OR lhp.ma_hp = ?) "
                + "GROUP BY lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, lhp.ten_gv, lhp.thoi_gian_hoc, lhp.si_so_toi_da "
                + "ORDER BY lhp.ma_lhp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + tuKhoa + "%"); // mã lớp HP
        ps.setString(2, "%" + tuKhoa + "%"); // tên lớp HP
        ps.setString(3, "%" + tuKhoa + "%"); // giảng viên
        ps.setString(4, maHp);               // kiểm tra có lọc không
        ps.setString(5, maHp);               // mã học phần cần lọc
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            LopHocPhan l = new LopHocPhan();
            l.setMaLhp(rs.getString("ma_lhp"));
            l.setTenLhp(rs.getString("ten_lhp"));
            l.setMaHp(rs.getString("ma_hp"));
            l.setTenHp(rs.getString("ten_hp"));
            l.setTenGv(rs.getString("ten_gv"));
            l.setThoiGianHoc(rs.getString("thoi_gian_hoc"));
            l.setSiSoToiDa(rs.getInt("si_so_toi_da"));
            l.setDaDangKy(rs.getInt("da_dang_ky"));
            ds.add(l);
        }
        conn.close();
        return ds;
    }

    // Kiểm tra mã lớp học phần đã có chưa
    public boolean daTonTai(String maLhp) throws Exception {
        boolean coRoi = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_lhp FROM lop_hoc_phan WHERE ma_lhp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maLhp);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            coRoi = true;
        }
        conn.close();
        return coRoi;
    }

    // Đếm số sinh viên đã đăng ký 1 lớp học phần
    public int demDaDangKy(String maLhp) throws Exception {
        int so = 0;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT COUNT(*) FROM dang_ky WHERE ma_lhp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maLhp);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            so = rs.getInt(1);
        }
        conn.close();
        return so;
    }

    // Thêm lớp học phần
    public void them(LopHocPhan l) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO lop_hoc_phan(ma_lhp, ten_lhp, ma_hp, ten_gv, thoi_gian_hoc, si_so_toi_da) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, l.getMaLhp());
        ps.setString(2, l.getTenLhp());
        ps.setString(3, l.getMaHp());
        ps.setString(4, l.getTenGv());
        ps.setString(5, l.getThoiGianHoc());
        ps.setInt(6, l.getSiSoToiDa());
        ps.executeUpdate();
        conn.close();
    }

    // Sửa tên lớp, học phần, giảng viên, thời gian học, sĩ số theo mã lớp học phần
    public void sua(LopHocPhan l) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE lop_hoc_phan SET ten_lhp = ?, ma_hp = ?, ten_gv = ?, thoi_gian_hoc = ?, "
                + "si_so_toi_da = ? WHERE ma_lhp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, l.getTenLhp());
        ps.setString(2, l.getMaHp());
        ps.setString(3, l.getTenGv());
        ps.setString(4, l.getThoiGianHoc());
        ps.setInt(5, l.getSiSoToiDa());
        ps.setString(6, l.getMaLhp());
        ps.executeUpdate();
        conn.close();
    }

    // Xóa lớp học phần theo mã
    public void xoa(String maLhp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM lop_hoc_phan WHERE ma_lhp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maLhp);
        ps.executeUpdate();
        conn.close();
    }
    
//     // Lấy lớp học phần thuộc 1 khoa (màn đăng ký của sinh viên), kèm số tín chỉ và số SV đã đăng ký
//    public ArrayList<LopHocPhan> layTheoKhoa(String maKhoa) throws Exception {
//        ArrayList<LopHocPhan> ds = new ArrayList<>();
//        Connection conn = DatabaseConnection.getConnection();
//        String sql = "SELECT lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, hp.so_tin_chi, lhp.ten_gv, "
//                + "lhp.thoi_gian_hoc, lhp.si_so_toi_da, COUNT(dk.id) AS da_dang_ky "
//                + "FROM lop_hoc_phan lhp "
//                + "JOIN hoc_phan hp ON lhp.ma_hp = hp.ma_hp "
//                + "LEFT JOIN dang_ky dk ON dk.ma_lhp = lhp.ma_lhp "
//                + "WHERE hp.ma_khoa = ? "
//                + "GROUP BY lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, hp.so_tin_chi, lhp.ten_gv, "
//                + "lhp.thoi_gian_hoc, lhp.si_so_toi_da "
//                + "ORDER BY lhp.ma_hp, lhp.ma_lhp";
//        PreparedStatement ps = conn.prepareStatement(sql);
//        ps.setString(1, maKhoa);
//        ResultSet rs = ps.executeQuery();
//        while (rs.next()) {
//            LopHocPhan l = new LopHocPhan();
//            l.setMaLhp(rs.getString("ma_lhp"));
//            l.setTenLhp(rs.getString("ten_lhp"));
//            l.setMaHp(rs.getString("ma_hp"));
//            l.setTenHp(rs.getString("ten_hp"));
//            l.setSoTinChi(rs.getInt("so_tin_chi"));
//            l.setTenGv(rs.getString("ten_gv"));
//            l.setThoiGianHoc(rs.getString("thoi_gian_hoc"));
//            l.setSiSoToiDa(rs.getInt("si_so_toi_da"));
//            l.setDaDangKy(rs.getInt("da_dang_ky"));
//            ds.add(l);
//        }
//        conn.close();
//        return ds;
//    }
    
        // Lấy các lớp của 1 học phần (khi SV chọn học phần), kèm số SV đã đăng ký
    public ArrayList<LopHocPhan> layTheoHocPhan(String maHp) throws Exception {
        ArrayList<LopHocPhan> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, hp.so_tin_chi, lhp.ten_gv, "
                + "lhp.thoi_gian_hoc, lhp.si_so_toi_da, COUNT(dk.id) AS da_dang_ky "
                + "FROM lop_hoc_phan lhp "
                + "JOIN hoc_phan hp ON lhp.ma_hp = hp.ma_hp "
                + "LEFT JOIN dang_ky dk ON dk.ma_lhp = lhp.ma_lhp "
                + "WHERE lhp.ma_hp = ? "
                + "GROUP BY lhp.ma_lhp, lhp.ten_lhp, lhp.ma_hp, hp.ten_hp, hp.so_tin_chi, lhp.ten_gv, "
                + "lhp.thoi_gian_hoc, lhp.si_so_toi_da "
                + "ORDER BY lhp.ma_lhp";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maHp);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            LopHocPhan l = new LopHocPhan();
            l.setMaLhp(rs.getString("ma_lhp"));
            l.setTenLhp(rs.getString("ten_lhp"));
            l.setMaHp(rs.getString("ma_hp"));
            l.setTenHp(rs.getString("ten_hp"));
            l.setSoTinChi(rs.getInt("so_tin_chi"));
            l.setTenGv(rs.getString("ten_gv"));
            l.setThoiGianHoc(rs.getString("thoi_gian_hoc"));
            l.setSiSoToiDa(rs.getInt("si_so_toi_da"));
            l.setDaDangKy(rs.getInt("da_dang_ky"));
            ds.add(l);
        }
        conn.close();
        return ds;
    }
}
