/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import java.util.ArrayList;

import com.qlsv.dao.HocPhanDAO;
import com.qlsv.dao.KhoaDAO;
import com.qlsv.model.HocPhan;
import com.qlsv.model.Khoa;

/**
 *
 * @author nguyentrunghieu
 */
public class HocPhanService {
    HocPhanDAO dao = new HocPhanDAO();
    KhoaDAO khoaDao = new KhoaDAO();

    // Lấy danh sách học phần
    public ArrayList<HocPhan> layTatCa() throws Exception {
        return dao.layTatCa();
    }

    // Lấy danh sách khoa để đổ vào combobox
    public ArrayList<Khoa> layDanhSachKhoa() throws Exception {
        return khoaDao.layTatCa();
    }

    // Đổi chữ số tín chỉ sang số, chỉ nhận 1 đến 10
    private int kiemTraTinChi(String soTinChi) throws Exception {
        if (soTinChi.equals("")) {
            throw new Exception("Vui lòng nhập số tín chỉ");
        }
        int so;
        try {
            so = Integer.parseInt(soTinChi);
        } catch (Exception e) {
            throw new Exception("Số tín chỉ phải là số nguyên");
        }
        if (so < 1 || so > 10) {
            throw new Exception("Số tín chỉ phải từ 1 đến 10");
        }
        return so;
    }

    // Tìm học phần theo từ khóa và khoa
    public ArrayList<HocPhan> timKiem(String tuKhoa, String maKhoa) throws Exception {
        return dao.timKiem(tuKhoa, maKhoa);
    }

    // Kiểm tra dữ liệu rồi thêm học phần
    public void them(String maHp, String tenHp, String soTinChi, String maKhoa) throws Exception {
        maHp = maHp.toUpperCase(); // mã viết hoa: JAVA01
        if (maHp.equals("")) {
            throw new Exception("Vui lòng nhập mã học phần");
        }
        if (tenHp.equals("")) {
            throw new Exception("Vui lòng nhập tên học phần");
        }
        int so = kiemTraTinChi(soTinChi);
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa");
        }
        if (dao.daTonTai(maHp)) {
            throw new Exception("Mã học phần đã tồn tại");
        }
        dao.them(new HocPhan(maHp, tenHp, so, maKhoa));
    }

    // Kiểm tra dữ liệu rồi sửa học phần
    public void sua(String maHp, String tenHp, String soTinChi, String maKhoa) throws Exception {
        if (maHp.equals("")) {
            throw new Exception("Vui lòng chọn học phần cần sửa trong bảng");
        }
        if (tenHp.equals("")) {
            throw new Exception("Vui lòng nhập tên học phần");
        }
        int so = kiemTraTinChi(soTinChi);
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa");
        }
        dao.sua(new HocPhan(maHp, tenHp, so, maKhoa));
    }

    // Xóa học phần, nếu đã mở lớp học phần thì MySQL báo lỗi khóa ngoại
    public void xoa(String maHp) throws Exception {
        if (maHp.equals("")) {
            throw new Exception("Vui lòng chọn học phần cần xóa trong bảng");
        }
        try {
            dao.xoa(maHp);
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể xóa: học phần này đã có lớp học phần");
            }
            throw e;
        }
    }
}
