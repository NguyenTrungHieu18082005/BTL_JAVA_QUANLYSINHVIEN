/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.dao;

import com.qlsv.db.DatabaseConnection;
import com.qlsv.model.SinhVien;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class SinhVienDAO {
    // Câu SELECT chung: sinh viên kèm tên lớp, tên khoa
    private String sqlChung = "SELECT sv.ma_sv, sv.ho_ten, sv.khoa_hoc, sv.ngay_sinh, sv.ma_khoa, k.ten_khoa, "
            + "sv.ma_lop, l.ten_lop, sv.email "
            + "FROM sinh_vien sv "
            + "JOIN khoa k ON sv.ma_khoa = k.ma_khoa "
            + "JOIN lop l ON sv.ma_lop = l.ma_lop ";

    // Đọc 1 dòng ResultSet thành đối tượng SinhVien
    private SinhVien docSinhVien(ResultSet rs) throws Exception {
        SinhVien sv = new SinhVien();
        sv.setMaSv(rs.getString("ma_sv"));
        sv.setHoTen(rs.getString("ho_ten"));
        sv.setKhoaHoc(rs.getInt("khoa_hoc"));
        sv.setNgaySinh(rs.getString("ngay_sinh")); // MySQL trả về dạng 2005-03-12
        sv.setMaKhoa(rs.getString("ma_khoa"));
        sv.setTenKhoa(rs.getString("ten_khoa"));
        sv.setMaLop(rs.getString("ma_lop"));
        sv.setTenLop(rs.getString("ten_lop"));
        sv.setEmail(rs.getString("email"));
        return sv;
    }

    // Lấy tất cả sinh viên
    public ArrayList<SinhVien> layTatCa() throws Exception {
        ArrayList<SinhVien> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sqlChung + "ORDER BY sv.ma_sv");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ds.add(docSinhVien(rs));
        }
        conn.close();
        return ds;
    }

    // Tìm theo mã SV, họ tên hoặc email, kết hợp lọc theo khoa và lớp
    public ArrayList<SinhVien> timKiem(String tuKhoa, String maKhoa, String maLop) throws Exception {
        ArrayList<SinhVien> ds = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        String sql = sqlChung
                + "WHERE (sv.ma_sv LIKE ? OR sv.ho_ten LIKE ? OR sv.email LIKE ?) "
                + "AND (? = '' OR sv.ma_khoa = ?) "
                + "AND (? = '' OR sv.ma_lop = ?) "
                + "ORDER BY sv.ma_sv";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + tuKhoa + "%"); // mã SV
        ps.setString(2, "%" + tuKhoa + "%"); // họ tên
        ps.setString(3, "%" + tuKhoa + "%"); // email
        ps.setString(4, maKhoa);             // rỗng = không lọc khoa
        ps.setString(5, maKhoa);
        ps.setString(6, maLop);              // rỗng = không lọc lớp
        ps.setString(7, maLop);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ds.add(docSinhVien(rs));
        }
        conn.close();
        return ds;
    }

    // Kiểm tra mã sinh viên đã có chưa
    public boolean daTonTai(String maSv) throws Exception {
        boolean coRoi = false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT ma_sv FROM sinh_vien WHERE ma_sv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            coRoi = true;
        }
        conn.close();
        return coRoi;
    }
    
    

    // Thêm sinh viên = cấp tài khoản, mật khẩu được mã hóa SHA2
    public void them(SinhVien sv) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO sinh_vien(ma_sv, ho_ten, khoa_hoc, ngay_sinh, ma_khoa, ma_lop, email, mat_khau) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, SHA2(?, 256))";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, sv.getMaSv());
        ps.setString(2, sv.getHoTen());
        ps.setInt(3, sv.getKhoaHoc());
        ps.setString(4, sv.getNgaySinh());
        ps.setString(5, sv.getMaKhoa());
        ps.setString(6, sv.getMaLop());
        ps.setString(7, sv.getEmail());
        ps.setString(8, sv.getMatKhau());
        ps.executeUpdate();
        conn.close();
    }

    // Sửa thông tin sinh viên theo mã (không đổi mã, email, mật khẩu)
    public void sua(SinhVien sv) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE sinh_vien SET ho_ten = ?, khoa_hoc = ?, ngay_sinh = ?, ma_khoa = ?, ma_lop = ? "
                + "WHERE ma_sv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, sv.getHoTen());
        ps.setInt(2, sv.getKhoaHoc());
        ps.setString(3, sv.getNgaySinh());
        ps.setString(4, sv.getMaKhoa());
        ps.setString(5, sv.getMaLop());
        ps.setString(6, sv.getMaSv());
        ps.executeUpdate();
        conn.close();
    }

    // Đổi mật khẩu sinh viên (khi Sửa có nhập mật khẩu mới)
    public void doiMatKhau(String maSv, String matKhau) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE sinh_vien SET mat_khau = SHA2(?, 256) WHERE ma_sv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, matKhau);
        ps.setString(2, maSv);
        ps.executeUpdate();
        conn.close();
    }

    // Xóa sinh viên theo mã
    public void xoa(String maSv) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM sinh_vien WHERE ma_sv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ps.executeUpdate();
        conn.close();
    }
    
    public SinhVien dangNhap(String maSv, String email, String matKhau) throws Exception {
        SinhVien sv = null;
        Connection conn = DatabaseConnection.getConnection();
        String sql = sqlChung + "WHERE sv.ma_sv = ? AND sv.email = ? AND sv.mat_khau = SHA2(?, 256)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, maSv);
        ps.setString(2, email);
        ps.setString(3, matKhau);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            sv = docSinhVien(rs); // dùng lại hàm đọc 1 dòng đã có
        }
        conn.close();
        return sv;
    }
}
