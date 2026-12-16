/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;

import com.qlsv.dao.DangKyDAO;
import com.qlsv.dao.HocPhanDAO;
import com.qlsv.model.DangKy;
import com.qlsv.model.HocPhan;
import java.util.ArrayList;

/**
 *
 * @author nguyentrunghieu
 */
public class DiemService {
    DangKyDAO dao = new DangKyDAO();
    HocPhanDAO hpDao = new HocPhanDAO();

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
    
    // ===== Phần GIÁO VIÊN nhập điểm =====

    // Lấy học phần cho combobox
    public ArrayList<HocPhan> layDanhSachHocPhan() throws Exception {
        return hpDao.layTatCa();
    }

    // Lấy danh sách SV đã đăng ký 1 học phần (kèm điểm), tìm theo mã SV, họ tên, lớp HP
    public ArrayList<DangKy> layDiemTheoHocPhan(String maHp, String tuKhoa) throws Exception {
        return dao.layTheoHocPhan(maHp, tuKhoa);
    }

    // Kiểm tra 1 ô điểm: trống -> null (chưa có điểm), phải là số từ 0 đến 10
    private String kiemTraDiem(String diem, String tenDiem) throws Exception {
        diem = diem.trim().replace(",", "."); // cho phép gõ 8,5
        if (diem.equals("")) {
            return null;
        }
        double d;
        try {
            d = Double.parseDouble(diem);
        } catch (Exception e) {
            throw new Exception("Điểm " + tenDiem + " phải là số");
        }
        if (d < 0 || d > 10) {
            throw new Exception("Điểm " + tenDiem + " phải từ 0 đến 10");
        }
        return diem;
    }

    // Kiểm tra rồi lưu điểm cho sinh viên đang chọn
    public void luuDiem(DangKy dk, String diemGk, String diemCk) throws Exception {
        if (dk == null) {
            throw new Exception("Vui lòng chọn sinh viên trong bảng");
        }
        String gk = kiemTraDiem(diemGk, "giữa kỳ");
        String ck = kiemTraDiem(diemCk, "cuối kỳ");
        if (gk == null && ck == null) {
            throw new Exception("Vui lòng nhập ít nhất 1 điểm (muốn xóa hết thì bấm Xóa điểm)");
        }
        String maGv = AuthService.taiKhoanHienTai.getMaGv(); // GV đang đăng nhập
        dao.capNhatDiem(dk.getId(), gk, ck, maGv);
    }

    // Xóa điểm của sinh viên đang chọn
    public void xoaDiem(DangKy dk) throws Exception {
        if (dk == null) {
            throw new Exception("Vui lòng chọn sinh viên trong bảng");
        }
        String maGv = AuthService.taiKhoanHienTai.getMaGv();
        dao.xoaDiem(dk.getId(), maGv);
    }

    // Tính thử tổng kết để hiện lên label khi đang gõ (chưa lưu)
    // Quy chế Thăng Long (không có chuyên cần):
    //   GK >= 7 và CK >= GK -> tổng kết = CK
    //   còn lại             -> tổng kết = GK*40% + CK*60%
    // Thiếu 1 điểm hoặc gõ sai thì trả về ""
    public String tinhTongKet(String diemGk, String diemCk) {
        try {
            String gk = kiemTraDiem(diemGk, "giữa kỳ");
            String ck = kiemTraDiem(diemCk, "cuối kỳ");
            if (gk == null || ck == null) {
                return "";
            }
            double diemGK = Double.parseDouble(gk);
            double diemCK = Double.parseDouble(ck);

            double tong;
            if (diemGK >= 7 && diemCK >= diemGK) {
                tong = diemCK;                       // thi cuối kỳ tốt hơn -> lấy luôn CK
            } else {
                tong = diemGK * 0.4 + diemCK * 0.6;
            }
            tong = Math.round(tong * 100) / 100.0; // làm tròn 2 số lẻ giống MySQL
            return String.valueOf(tong);
        } catch (Exception e) {
            return "";
        }
    }
}
