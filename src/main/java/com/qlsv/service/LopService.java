/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.KhoaDAO;
import com.qlsv.dao.LopDAO;
import com.qlsv.model.Khoa;
import com.qlsv.model.Lop;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class LopService {
    
    LopDAO dao = new LopDAO();
    KhoaDAO khoaDao = new KhoaDAO();

    // Lấy danh sách lớp
    public ArrayList<Lop> layTatCa() throws Exception {
        return dao.layTatCa();
    }

    // Lấy danh sách khoa để đổ vào combobox
    public ArrayList<Khoa> layDanhSachKhoa() throws Exception {
        return khoaDao.layTatCa();
    }

    // Đổi chữ sĩ số sang số, báo lỗi nếu không hợp lệ
    private int kiemTraSiSo(String siSo) throws Exception {
        if (siSo.equals("")) {
            throw new Exception("Vui lòng nhập sĩ số");
        }
        int so;
        try {
            so = Integer.parseInt(siSo);
        } catch (Exception e) {
            throw new Exception("Sĩ số phải là số nguyên");
        }
        if (so < 0) {
            throw new Exception("Sĩ số không được âm");
        }
        return so;
    }

    // Kiểm tra dữ liệu rồi thêm lớp
    public void them(String maLop, String tenLop, String maKhoa, String siSo) throws Exception {
        maLop = maLop.toUpperCase(); // mã lớp viết hoa: CNTT01
        if (maLop.equals("")) {
            throw new Exception("Vui lòng nhập mã lớp");
        }
        if (tenLop.equals("")) {
            throw new Exception("Vui lòng nhập tên lớp");
        }
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa");
        }
        int so = kiemTraSiSo(siSo);
        if (dao.daTonTai(maLop)) {
            throw new Exception("Mã lớp đã tồn tại");
        }
        dao.them(new Lop(maLop, tenLop, maKhoa, so));
    }

    // Kiểm tra dữ liệu rồi sửa lớp
    public void sua(String maLop, String tenLop, String maKhoa, String siSo) throws Exception {
        if (maLop.equals("")) {
            throw new Exception("Vui lòng chọn lớp cần sửa trong bảng");
        }
        if (tenLop.equals("")) {
            throw new Exception("Vui lòng nhập tên lớp");
        }
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa");
        }
        int so = kiemTraSiSo(siSo);
        try {
            dao.sua(new Lop(maLop, tenLop, maKhoa, so));
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể đổi khoa: lớp này đang có sinh viên");
            }
            throw e;
        }
    }

    // Xóa lớp, nếu lớp còn sinh viên thì MySQL báo lỗi khóa ngoại
    public void xoa(String maLop) throws Exception {
        if (maLop.equals("")) {
            throw new Exception("Vui lòng chọn lớp cần xóa trong bảng");
        }
        try {
            dao.xoa(maLop);
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể xóa: lớp này đang có sinh viên");
            }
            throw e;
        }
    }
    
}
