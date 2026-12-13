/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.DangKyDAO;
import com.qlsv.model.DangKy;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class XemDiemService {
    DangKyDAO dao = new DangKyDAO();

    // Lấy bảng điểm của sinh viên (các lớp đã đăng ký, kèm điểm và điểm hệ 4)
    public ArrayList<DangKy> layBangDiem(String maSv) throws Exception {
        return dao.layTheoSinhVien(maSv);
    }

    // Tổng tín chỉ của các môn đã có điểm (dùng tính GPA)
    public int tinhTinChiCoDiem(ArrayList<DangKy> ds) {
        int tong = 0;
        for (DangKy dk : ds) {
            if (dk.getDiemHe4() != null) {
                tong = tong + dk.getSoTinChi();
            }
        }
        return tong;
    }

    // GPA hệ 4 = tổng (điểm hệ 4 x tín chỉ) / tổng tín chỉ, chỉ tính môn đã có điểm
    public double tinhGpa(ArrayList<DangKy> ds) {
        double tongDiem = 0;
        int tongTinChi = 0;
        for (DangKy dk : ds) {
            if (dk.getDiemHe4() != null) {
                tongDiem = tongDiem + Double.parseDouble(dk.getDiemHe4()) * dk.getSoTinChi();
                tongTinChi = tongTinChi + dk.getSoTinChi();
            }
        }
        if (tongTinChi == 0) {
            return 0;
        }
        return tongDiem / tongTinChi;
    }

    // Xếp loại theo GPA hệ 4
    public String xepLoai(double gpa) {
        if (gpa >= 3.6) {
            return "Xuất sắc";
        } else if (gpa >= 3.2) {
            return "Giỏi";
        } else if (gpa >= 2.5) {
            return "Khá";
        } else if (gpa >= 2.0) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

    // Kết quả 1 môn: Đạt nếu tổng kết >= 4.0
    public String ketQua(DangKy dk) {
        if (dk.getDiemTongKet() == null) {
            return "Chưa có điểm";
        }
        if (Double.parseDouble(dk.getDiemTongKet()) >= 4.0) {
            return "Đạt";
        }
        return "Không đạt";
    }
    
}
