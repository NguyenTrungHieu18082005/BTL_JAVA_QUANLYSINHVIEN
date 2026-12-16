/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import java.util.ArrayList;

import com.qlsv.dao.HocPhanDAO;
import com.qlsv.dao.LopHocPhanDAO;
import com.qlsv.model.HocPhan;
import com.qlsv.model.LopHocPhan;
/**
 *
 * @author nguyentrunghieu
 */
public class LopHocPhanService {
    LopHocPhanDAO dao = new LopHocPhanDAO();
    HocPhanDAO hocPhanDao = new HocPhanDAO();

    // Lấy danh sách lớp học phần
    public ArrayList<LopHocPhan> layTatCa() throws Exception {
        return dao.layTatCa();
    }

    // Tìm lớp học phần theo từ khóa và học phần
    public ArrayList<LopHocPhan> timKiem(String tuKhoa, String maHp) throws Exception {
        return dao.timKiem(tuKhoa, maHp);
    }

    // Lấy danh sách học phần để đổ vào combobox
    public ArrayList<HocPhan> layDanhSachHocPhan() throws Exception {
        return hocPhanDao.layTatCa();
    }

    // Đổi chữ sĩ số sang số, phải lớn hơn 0
    private int kiemTraSiSo(String siSo) throws Exception {
        if (siSo.equals("")) {
            throw new Exception("Vui lòng nhập sĩ số tối đa");
        }
        int so;
        try {
            so = Integer.parseInt(siSo);
        } catch (Exception e) {
            throw new Exception("Sĩ số tối đa phải là số nguyên");
        }
        if (so <= 0) {
            throw new Exception("Sĩ số tối đa phải lớn hơn 0");
        }
        return so;
    }

    // Kiểm tra dữ liệu rồi thêm lớp học phần
    public void them(String maLhp, String tenLhp, String maHp, String tenGv, String thoiGianHoc, String siSo) throws Exception {
        maLhp = maLhp.toUpperCase(); // mã viết hoa: JAVA01-N01
        if (maLhp.equals("")) {
            throw new Exception("Vui lòng nhập mã lớp học phần");
        }
        if (tenLhp.equals("")) {
            throw new Exception("Vui lòng nhập tên lớp học phần");
        }
        if (maHp.equals("")) {
            throw new Exception("Vui lòng chọn học phần");
        }
        int so = kiemTraSiSo(siSo);
        if (dao.daTonTai(maLhp)) {
            throw new Exception("Mã lớp học phần đã tồn tại");
        }
        dao.them(new LopHocPhan(maLhp, tenLhp, maHp, tenGv, thoiGianHoc, so));
    }

    // Kiểm tra dữ liệu rồi sửa lớp học phần
    public void sua(String maLhp, String tenLhp, String maHp, String tenGv, String thoiGianHoc, String siSo) throws Exception {
        if (maLhp.equals("")) {
            throw new Exception("Vui lòng chọn lớp học phần cần sửa trong bảng");
        }
        if (tenLhp.equals("")) {
            throw new Exception("Vui lòng nhập tên lớp học phần");
        }
        if (maHp.equals("")) {
            throw new Exception("Vui lòng chọn học phần");
        }
        int so = kiemTraSiSo(siSo);
        // Không cho giảm sĩ số nhỏ hơn số SV đã đăng ký
        int daDangKy = dao.demDaDangKy(maLhp);
        if (so < daDangKy) {
            throw new Exception("Sĩ số tối đa không được nhỏ hơn số SV đã đăng ký (" + daDangKy + ")");
        }
        try {
            dao.sua(new LopHocPhan(maLhp, tenLhp, maHp, tenGv, thoiGianHoc, so));
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể đổi học phần: lớp này đã có sinh viên đăng ký");
            }
            throw e;
        }
    }

    // Xóa lớp học phần, nếu đã có SV đăng ký thì MySQL báo lỗi khóa ngoại
    public void xoa(String maLhp) throws Exception {
        if (maLhp.equals("")) {
            throw new Exception("Vui lòng chọn lớp học phần cần xóa trong bảng");
        }
        try {
            dao.xoa(maLhp);
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể xóa: lớp học phần này đã có sinh viên đăng ký");
            }
            throw e;
        }
    }
}
