/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.TaiKhoanAdminDAO;
import com.qlsv.model.TaiKhoan;
import com.qlsv.dao.SinhVienDAO;
import com.qlsv.model.SinhVien;
/**
 *
 * @author nguyentrunghieu
 */
public class AuthService {
     TaiKhoanAdminDAO dao = new TaiKhoanAdminDAO();
     
     // Lưu tài khoản đang đăng nhập để các màn hình khác dùng
    public static TaiKhoan taiKhoanHienTai;


    // Kiểm tra dữ liệu nhập rồi đăng ký tài khoảnword
    public void dangKy(String maGv ,String hoTen, String email, String  password ,String conifrmPassword) throws Exception {
        if (hoTen.equals("")) {
            throw new Exception("Vui lòng nhập họ tên");
        }
        if (email.equals("")) {
            throw new Exception("Vui lòng nhập email");
        }
        // Email dạng: ten@tenmien.com
        if (!email.matches("[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]+")) {
            throw new Exception("Email không đúng định dạng");
        }
        if (password.length() < 6) {
            throw new Exception("Mật khẩu phải có ít nhất 6 ký tự");
        }
        if (dao.kiemTraEmail(email)) {
            throw new Exception("Email đã được đăng ký");
        }
        if (!password.equals(conifrmPassword)) {
            throw new Exception("Mật khẩu xác nhận không khớp");
        }
        if (!password.equals(conifrmPassword)) {
            throw new Exception("Mật khẩu xác nhận không khớp");
        }
        if (dao.kiemTraMaGv(maGv)) {
            throw new Exception("Mã Giao viên đã tồn tại");
        }
        if (maGv.equals("")) {
            throw new Exception("Mã Giảng viên không được bỏ trống ");
        }

        TaiKhoan tk = new TaiKhoan();
        tk.setMaGv(maGv);
        tk.setHoTen(hoTen);
        tk.setEmail(email);
        tk.setMatKhau(password);
        dao.them(tk);
    }
    
    
    public TaiKhoan dangNhap(String email, String maGv, String matKhau) throws Exception {
        if (email.equals("")) {
            throw new Exception("Vui lòng nhập email");
        }
        if (maGv.equals("")) {
            throw new Exception("Vui lòng nhập mã giảng viên");
        }
        if (matKhau.equals("")) {
            throw new Exception("Vui lòng nhập mật khẩu");
        }
        // Tìm trong CSDL tài khoản khớp cả 3
        TaiKhoan tk = dao.dangNhap(email, maGv, matKhau);
        if (tk == null) {
            throw new Exception("Sai email, mã giảng viên hoặc mật khẩu");
        }
        taiKhoanHienTai = tk;
        return tk;
    }
    
    
    // ===== PHẦN SINH VIÊN =====
    // Lưu sinh viên đang đăng nhập để các màn hình sinh viên dùng
    public static SinhVien sinhVienHienTai;

    SinhVienDAO svDao = new SinhVienDAO();

    // Kiểm tra dữ liệu nhập rồi đăng nhập sinh viên (mã SV + email + mật khẩu)
    public SinhVien dangNhapSinhVien(String maSv, String email, String matKhau) throws Exception {
        maSv = maSv.toUpperCase(); // mã SV luôn viết hoa: A45001
        if (maSv.equals("")) {
            throw new Exception("Vui lòng nhập mã sinh viên");
        }
        if (email.equals("")) {
            throw new Exception("Vui lòng nhập email");
        }
        // Email dạng: ten@tenmien.com
        if (!email.matches("[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]+")) {
            throw new Exception("Email không đúng định dạng");
        }
        if (matKhau.equals("")) {
            throw new Exception("Vui lòng nhập mật khẩu");
        }
        SinhVien sv = svDao.dangNhap(maSv, email, matKhau);
        if (sv == null) {
            throw new Exception("Sai mã sinh viên, email hoặc mật khẩu");
        }
        sinhVienHienTai = sv;
        return sv;
    }

    // Sinh viên tự đổi mật khẩu (phải nhập đúng mật khẩu cũ)
    public void doiMatKhauSinhVien(String matKhauCu, String matKhauMoi, String xacNhan) throws Exception {
        String maSv = sinhVienHienTai.getMaSv();
        String email = sinhVienHienTai.getEmail();
        if (svDao.dangNhap(maSv, email, matKhauCu) == null) {
            throw new Exception("Mật khẩu cũ không đúng");
        }
        if (matKhauMoi.length() < 6) {
            throw new Exception("Mật khẩu mới phải có ít nhất 6 ký tự");
        }
        if (!matKhauMoi.equals(xacNhan)) {
            throw new Exception("Mật khẩu xác nhận không khớp");
        }
        svDao.doiMatKhau(maSv, matKhauMoi);
    }
}
