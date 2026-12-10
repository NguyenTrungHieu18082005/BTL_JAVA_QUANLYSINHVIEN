/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.KhoaDAO;
import com.qlsv.model.Khoa;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class KhoaService {
    KhoaDAO dao = new KhoaDAO();
    
    public ArrayList<Khoa> layTatCa() throws Exception {
        return dao.layTatCa();
    }
    
    // Kiểm tra dữ liệu rồi thêm khoa
    public void them(String maKhoa, String tenKhoa) throws Exception {
        maKhoa = maKhoa.toUpperCase(); 
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng nhập mã khoa");
        }
        if (tenKhoa.equals("")) {
            throw new Exception("Vui lòng nhập tên khoa");
        }
        if (dao.checkKhoa(maKhoa)) {
            throw new Exception("Mã khoa đã tồn tại");
        }
        
        Khoa k = new Khoa();
        k.setMaKhoa(maKhoa);
        k.setTenKhoa(tenKhoa);
        dao.themKhoa(k);
    }
    
    // Kiểm tra dữ liệu rồi sửa tên khoa
    public void sua(String maGoc, String maKhoa, String tenKhoa) throws Exception {
        maKhoa = maKhoa.toUpperCase();
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng nhập mã khoa");
        }
        if (tenKhoa.equals("")) {
            throw new Exception("Vui lòng nhập tên khoa");
        }
        // Có đổi mã thì kiểm tra trùng
        if (!maKhoa.equals(maGoc) && dao.checkKhoa(maKhoa)) {
            throw new Exception("Mã khoa " + maKhoa + " đã tồn tại");
        }
        dao.suaKhoa(maGoc, maKhoa, tenKhoa);
    }

    // Xóa khoa, nếu khoa còn lớp/học phần thì MySQL báo lỗi khóa ngoại
    public void xoa(String maKhoa) throws Exception {
        if (maKhoa.equals("")) {
            throw new Exception("Vui lòng chọn khoa cần xóa trong bảng");
        }
        try {
            dao.xoaKhoa(maKhoa);
        } catch (Exception e) {
            if (e.getMessage().contains("foreign key")) {
                throw new Exception("Không thể xóa: khoa này đang có lớp hoặc học phần");
            }
            throw e;
        }
    }
}
