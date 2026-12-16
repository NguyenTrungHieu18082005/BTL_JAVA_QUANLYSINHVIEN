/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.DangKy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class DangKyDAO {
   // Lấy các lớp học phần SV đã đăng ký, kèm điểm, điểm hệ 4 và số giây còn được hủy
    public ArrayList<DangKy> layTheoSinhVien(String maSv) throws Exception {
        ArrayList<DangKy> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT dk.id, dk.ma_sv, dk.ma_lhp, dk.ma_hp, hp.ten_hp, hp.so_tin_chi, dk.thoi_gian_dk, "
                + "TIMESTAMPDIFF(SECOND, NOW(), dk.thoi_gian_dk + INTERVAL 2 MINUTE) AS con_lai, "
                + " dk.diem_gk, dk.diem_ck, dk.diem_tong_ket, v.diem_he4 "
                + "FROM dang_ky dk "
                + "JOIN hoc_phan hp ON dk.ma_hp = hp.ma_hp "
                + "LEFT JOIN v_diem_he4 v ON v.id = dk.id "
                + "WHERE dk.ma_sv = ? "
                + "ORDER BY dk.thoi_gian_dk DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            DangKy dk = new DangKy();
            dk.setId(rs.getInt("id"));
            dk.setMaSv(rs.getString("ma_sv"));
            dk.setMaLhp(rs.getString("ma_lhp"));
            dk.setMaHp(rs.getString("ma_hp"));
            dk.setTenHp(rs.getString("ten_hp"));
            dk.setSoTinChi(rs.getInt("so_tin_chi"));
            dk.setThoiGianDk(rs.getString("thoi_gian_dk"));
            dk.setConLai(rs.getInt("con_lai"));
            dk.setDiemGk(rs.getString("diem_gk"));
            dk.setDiemCk(rs.getString("diem_ck"));
            dk.setDiemTongKet(rs.getString("diem_tong_ket"));
            dk.setDiemHe4(rs.getString("diem_he4"));
            ds.add(dk);
        }
        conn.close();
        return ds;
    }

    // Tìm lớp mà SV đã đăng ký của 1 môn; chưa đăng ký môn đó thì trả về ""
    public String timLopDaDangKy(String maSv, String maHp) throws Exception {
        String maLhp = "";
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_lhp FROM dang_ky WHERE ma_sv = ? AND ma_hp = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ps.setString(2, maHp);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            maLhp = rs.getString("ma_lhp");
        }
        conn.close();
        return maLhp;
    }

    // Thêm 1 dòng đăng ký, thời gian đăng ký = lúc bấm (NOW())
    public void them(String maSv, String maLhp, String maHp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO dang_ky(ma_sv, ma_lhp, ma_hp, thoi_gian_dk) VALUES (?, ?, ?, NOW())";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ps.setString(2, maLhp);
        ps.setString(3, maHp);
        ps.executeUpdate();
        conn.close();
    }

    // Hủy đăng ký, chỉ xóa được nếu chưa quá 2 phút. Trả về số dòng đã xóa (0 = quá hạn)
    public int huy(String maSv, String maLhp) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM dang_ky WHERE ma_sv = ? AND ma_lhp = ? "
                + "AND NOW() <= thoi_gian_dk + INTERVAL 2 MINUTE";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ps.setString(2, maLhp);
        int soDong = ps.executeUpdate();
        conn.close();
        return soDong;
    }
    
    // ===== Thêm cho màn Quản lý điểm (GV) =====

    // Lấy mọi SV đã đăng ký 1 học phần (tất cả các lớp), kèm điểm và người cập nhật
        // ===== Thêm cho màn Quản lý điểm (GV) =====

    // Lấy mọi SV đã đăng ký 1 học phần (tất cả các lớp), kèm điểm và người cập nhật
    // Tìm theo mã SV, họ tên hoặc mã lớp học phần (từ khóa rỗng = lấy tất cả)
    public ArrayList<DangKy> layTheoHocPhan(String maHp, String tuKhoa) throws Exception {
        ArrayList<DangKy> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT dk.id, dk.ma_sv, sv.ho_ten, dk.ma_lhp, dk.ma_hp, "
                + "dk.diem_gk, dk.diem_ck, dk.diem_tong_ket, "
                + "dk.nguoi_cap_nhat, tk.ho_ten AS ten_nguoi_cap_nhat, "
                + "DATE_FORMAT(dk.ngay_cap_nhat, '%Y-%m-%d %H:%i') AS ngay_cap_nhat "
                + "FROM dang_ky dk "
                + "JOIN sinh_vien sv ON sv.ma_sv = dk.ma_sv "
                + "LEFT JOIN tai_khoan tk ON tk.ma_gv = dk.nguoi_cap_nhat "
                + "WHERE dk.ma_hp = ? "
                + "AND (dk.ma_sv LIKE ? OR sv.ho_ten LIKE ? OR dk.ma_lhp LIKE ?) "
                + "ORDER BY dk.ma_lhp, dk.ma_sv";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maHp);
        ps.setString(2, "%" + tuKhoa + "%"); // mã SV
        ps.setString(3, "%" + tuKhoa + "%"); // họ tên
        ps.setString(4, "%" + tuKhoa + "%"); // mã lớp học phần
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            DangKy dk = new DangKy();
            dk.setId(rs.getInt("id"));
            dk.setMaSv(rs.getString("ma_sv"));
            dk.setHoTen(rs.getString("ho_ten"));
            dk.setMaLhp(rs.getString("ma_lhp"));
            dk.setMaHp(rs.getString("ma_hp"));
            dk.setDiemGk(rs.getString("diem_gk"));          // chưa có điểm -> null
            dk.setDiemCk(rs.getString("diem_ck"));
            dk.setDiemTongKet(rs.getString("diem_tong_ket"));
            dk.setNguoiCapNhat(rs.getString("nguoi_cap_nhat"));
            dk.setTenNguoiCapNhat(rs.getString("ten_nguoi_cap_nhat"));
            dk.setNgayCapNhat(rs.getString("ngay_cap_nhat"));
            ds.add(dk);
        }
        conn.close();
        return ds;
    }

    // Lưu điểm 1 dòng đăng ký, ghi người cập nhật và thời điểm lưu (NOW())
    // Điểm = null nghĩa là để trống (chưa có điểm)
    public void capNhatDiem(int id, String diemGk, String diemCk, String maGv) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE dang_ky SET diem_gk = ?, diem_ck = ?, "
                + "nguoi_cap_nhat = ?, ngay_cap_nhat = NOW() WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, diemGk);
        ps.setString(2, diemCk);
        ps.setString(3, maGv);
        ps.setInt(4, id);
        ps.executeUpdate();
        conn.close();
    }

    // Xóa điểm: đặt 2 điểm về NULL, vẫn ghi ai xóa và lúc nào
    public void xoaDiem(int id, String maGv) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE dang_ky SET diem_gk = NULL, diem_ck = NULL, "
                + "nguoi_cap_nhat = ?, ngay_cap_nhat = NOW() WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maGv);
        ps.setInt(2, id);
        ps.executeUpdate();
        conn.close();
    }
}
