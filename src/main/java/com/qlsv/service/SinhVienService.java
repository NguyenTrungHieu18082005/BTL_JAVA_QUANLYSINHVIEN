/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.KhoaDAO;
import com.qlsv.dao.LopDAO;
import com.qlsv.dao.SinhVienDAO;
import com.qlsv.model.Khoa;
import com.qlsv.model.Lop;
import com.qlsv.model.SinhVien;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author nguyentrunghieu
 */
public class SinhVienService {
    SinhVienDAO dao = new SinhVienDAO();
    KhoaDAO khoaDao = new KhoaDAO();
    LopDAO lopDao = new LopDAO();

    // Lấy danh sách sinh viên
    public ArrayList<SinhVien> layTatCa() throws Exception {
        return dao.layTatCa();
    }

    // Lấy danh sách khoa cho combobox
    public ArrayList<Khoa> layDanhSachKhoa() throws Exception {
        return khoaDao.layTatCa();
    }

    // Lấy danh sách lớp của 1 khoa cho combobox lớp
    public ArrayList<Lop> layLopTheoKhoa(String maKhoa) throws Exception {
        return lopDao.layTheoKhoa(maKhoa);
    }

    // Tạo email từ mã SV: A45001 -> A45001@thanglong.edu.vn
    public String taoEmail(String maSv) {
        return maSv.toUpperCase() + "@thanglong.edu.vn";
    }

    private int kiemTraKhoaHoc(String khoaHoc) throws Exception {
        khoaHoc = khoaHoc.toUpperCase();
        if (khoaHoc.startsWith("K")) {
            khoaHoc = khoaHoc.substring(1);
        }
        if (khoaHoc.equals("")) {
            throw new Exception("Vui lòng nhập khóa (ví dụ 35)");
        }
        int so;
        try {
            so = Integer.parseInt(khoaHoc);
        } catch (Exception e) {
            throw new Exception("Khóa phải là số, ví dụ 35");
        }
        if (so <= 0) {
            throw new Exception("Khóa phải lớn hơn 0");
        }
        return so;
    }

    // Kiểm tra ngày sinh đúng dạng yyyy-MM-dd và không ở tương lai
    private void kiemTraNgaySinh(String ngaySinh) throws Exception {
        if (ngaySinh.equals("")) {
            throw new Exception("Vui lòng nhập ngày sinh (yyyy-MM-dd)");
        }
        LocalDate ngay;
        try {
            ngay = LocalDate.parse(ngaySinh); // sai dạng hoặc ngày không có (30/02) sẽ lỗi
        } catch (Exception e) {
            throw new Exception("Ngày sinh không hợp lệ, nhập dạng yyyy-MM-dd, ví dụ 2005-03-12");
        }
        if (ngay.isAfter(LocalDate.now())) {
            throw new Exception("Ngày sinh không được ở tương lai");
        }
    }

    // Kiểm tra các ô chung của Thêm và Sửa
    private void kiemTraChung(String hoTen, String maKhoa, String maLop) throws Exception {
        if (hoTen.equals("")) {
            throw new Exception("Vui lòng nhập họ tên");
        }
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa");
        }
        if (maLop.equals("")) {
            throw new Exception("Khoa này chưa có lớp, vui lòng thêm lớp trước");
        }
    }

    // Kiểm tra dữ liệu rồi thêm sinh viên (cấp tài khoản)
    public void them(String maSv, String hoTen, String khoaHoc, String ngaySinh, String maKhoa, String maLop, String matKhau) throws Exception {
        maSv = maSv.toUpperCase(); 
        if (maSv.equals("")) {
            throw new Exception("Vui lòng nhập mã sinh viên");
        }
        if (maSv.contains(" ")) {
            throw new Exception("Mã sinh viên không được có dấu cách");
        }
        kiemTraChung(hoTen, maKhoa, maLop);
        int khoa = kiemTraKhoaHoc(khoaHoc);
        kiemTraNgaySinh(ngaySinh);
        if (dao.daTonTai(maSv)) {
            throw new Exception("Mã sinh viên đã tồn tại");
        }
        
        if (matKhau.equals("")) {
            matKhau = maSv;
        }
        SinhVien sv = new SinhVien(maSv, hoTen, khoa, ngaySinh, maKhoa, maLop, taoEmail(maSv));
        sv.setMatKhau(matKhau);
        dao.them(sv);
    }

    // Kiểm tra dữ liệu rồi sửa sinh viên
    public void sua(String maSv, String hoTen, String khoaHoc, String ngaySinh, String maKhoa, String maLop, String matKhau) throws Exception {
        if (maSv.equals("")) {
            throw new Exception("Vui lòng chọn sinh viên cần sửa trong bảng");
        }
        kiemTraChung(hoTen, maKhoa, maLop);
        int khoa = kiemTraKhoaHoc(khoaHoc);
        kiemTraNgaySinh(ngaySinh);
        dao.sua(new SinhVien(maSv, hoTen, khoa, ngaySinh, maKhoa, maLop, taoEmail(maSv)));
        // Có nhập mật khẩu mới thì đổi, để trống thì giữ mật khẩu cũ
        if (!matKhau.equals("")) {
            dao.doiMatKhau(maSv, matKhau);
        }
    }

    // Xóa sinh viên, nếu SV đã đăng ký học phần thì MySQL báo lỗi khóa ngoại
    public void xoa(String maSv) throws Exception {
        if (maSv.equals("")) {
            throw new Exception("Vui lòng chọn sinh viên cần xóa trong bảng");
        }
        try {
            dao.xoa(maSv);
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể xóa: sinh viên này đã đăng ký học phần");
            }
            throw e;
        }
    }

    // Tìm theo mã SV, họ tên, email, kết hợp lọc khoa và lớp
    public ArrayList<SinhVien> timKiem(String tuKhoa, String maKhoa, String maLop) throws Exception {
        return dao.timKiem(tuKhoa, maKhoa, maLop);
    }
}
