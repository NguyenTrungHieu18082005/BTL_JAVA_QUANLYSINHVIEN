/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.service;


import com.qlsv.dao.DangKyDAO;
import com.qlsv.dao.HocPhanDAO;
import com.qlsv.dao.LopHocPhanDAO;
import com.qlsv.model.DangKy;
import com.qlsv.model.HocPhan;
import com.qlsv.model.LopHocPhan;
import java.util.ArrayList;
/**
 *
 * @author nguyentrunghieu
 */
public class DangKyService {
    DangKyDAO dao = new DangKyDAO();
    LopHocPhanDAO lhpDao = new LopHocPhanDAO();
    HocPhanDAO hpDao = new HocPhanDAO();

    // Lấy các học phần thuộc khoa của sinh viên (bảng trên)
    public ArrayList<HocPhan> layHocPhan(String maKhoa) throws Exception {
        return hpDao.layTheoKhoa(maKhoa);
    }

    // Lấy các lớp của 1 học phần (bảng giữa, khi SV chọn học phần)
    public ArrayList<LopHocPhan> layLopTheoHocPhan(String maHp) throws Exception {
        return lhpDao.layTheoHocPhan(maHp);
    }

    // Trạng thái 1 học phần: SV đã đăng ký lớp nào của môn này chưa
    public String trangThaiHocPhan(HocPhan hp, ArrayList<DangKy> dsDaDangKy) {
        for (DangKy dk : dsDaDangKy) {
            if (dk.getMaHp().equals(hp.getMaHp())) {
                return "Đã đăng ký (" + dk.getMaLhp() + ")";
            }
        }
        return "";
    }

    // Lấy các lớp học phần sinh viên đã đăng ký (kèm điểm)
    public ArrayList<DangKy> layDaDangKy(String maSv) throws Exception {
        return dao.layTheoSinhVien(maSv);
    }

    // Kiểm tra rồi đăng ký 1 lớp học phần
    public void dangKy(String maSv, LopHocPhan lhp) throws Exception {
        if (lhp == null) {
            throw new Exception("Vui lòng chọn lớp học phần cần đăng ký");
        }
        // Mỗi môn chỉ được học 1 lớp
        String lopCu = dao.timLopDaDangKy(maSv, lhp.getMaHp());
        if (lopCu.equals(lhp.getMaLhp())) {
            throw new Exception("Bạn đã đăng ký lớp này rồi");
        }
        if (!lopCu.equals("")) {
            throw new Exception("Bạn đã đăng ký môn " + lhp.getTenHp() + " ở lớp " + lopCu
                    + ".\nMuốn đổi lớp thì hủy lớp cũ trước (trong 2 phút)");
        }
        // Đếm lại số SV đã đăng ký ngay lúc bấm để biết lớp đầy chưa
        int daDangKy = lhpDao.demDaDangKy(lhp.getMaLhp());
        if (daDangKy >= lhp.getSiSoToiDa()) {
            throw new Exception("Lớp " + lhp.getMaLhp() + " đã đủ " + lhp.getSiSoToiDa() + " sinh viên");
        }
        dao.them(maSv, lhp.getMaLhp(), lhp.getMaHp());
    }

    // Hủy đăng ký, chỉ được trong 2 phút kể từ lúc đăng ký
    public void huy(String maSv, DangKy dk) throws Exception {
        if (dk == null) {
            throw new Exception("Vui lòng chọn học phần cần hủy ở bảng dưới");
        }
        int soDong = dao.huy(maSv, dk.getMaLhp());
        if (soDong == 0) {
            throw new Exception("Đã quá 2 phút kể từ lúc đăng ký, không thể hủy");
        }
    }

    // Trạng thái của 1 lớp học phần đối với sinh viên (cột "Trạng thái" bảng lớp ở giữa)
    public String trangThaiLop(LopHocPhan lhp, ArrayList<DangKy> dsDaDangKy) {
        for (DangKy dk : dsDaDangKy) {
            if (dk.getMaLhp().equals(lhp.getMaLhp())) {
                return "Đã đăng ký";
            }
            if (dk.getMaHp().equals(lhp.getMaHp())) {
                return "Đã ĐK lớp khác";
            }
        }
        if (lhp.getDaDangKy() >= lhp.getSiSoToiDa()) {
            return "Đã đầy";
        }
        return "";
    }

    // Chữ cột "Hủy": còn bao lâu được hủy, ví dụ "Còn 1:25"
    public String trangThaiHuy(int conLai) {
        if (conLai <= 0) {
            return "Hết hạn hủy";
        }
        int phut = conLai / 60;
        int giay = conLai % 60;
        return "Còn " + phut + ":" + String.format("%02d", giay) + " để hủy";
    }

    // Tổng số tín chỉ đã đăng ký
    public int tinhTongTinChi(ArrayList<DangKy> ds) {
        int tong = 0;
        for (DangKy dk : ds) {
            tong = tong + dk.getSoTinChi();
        }
        return tong;
    }

//    // Tổng tín chỉ của các môn đã có điểm (dùng tính GPA)
//    public int tinhTinChiCoDiem(ArrayList<DangKy> ds) {
//        int tong = 0;
//        for (DangKy dk : ds) {
//            if (dk.getDiemHe4() != null) {
//                tong = tong + dk.getSoTinChi();
//            }
//        }
//        return tong;
//    }
//
//    // GPA hệ 4 = tổng (điểm hệ 4 x tín chỉ) / tổng tín chỉ, chỉ tính môn đã có điểm
//    public double tinhGpa(ArrayList<DangKy> ds) {
//        double tongDiem = 0;
//        int tongTinChi = 0;
//        for (DangKy dk : ds) {
//            if (dk.getDiemHe4() != null) {
//                tongDiem = tongDiem + Double.parseDouble(dk.getDiemHe4()) * dk.getSoTinChi();
//                tongTinChi = tongTinChi + dk.getSoTinChi();
//            }
//        }
//        if (tongTinChi == 0) {
//            return 0;
//        }
//        return tongDiem / tongTinChi;
//    }
//
//    // Xếp loại theo GPA hệ 4
//    public String xepLoai(double gpa) {
//        if (gpa >= 3.6) {
//            return "Xuất sắc";
//        } else if (gpa >= 3.2) {
//            return "Giỏi";
//        } else if (gpa >= 2.5) {
//            return "Khá";
//        } else if (gpa >= 2.0) {
//            return "Trung bình";
//        } else {
//            return "Yếu";
//        }
//    }
//
//    // Kết quả 1 môn: Đạt nếu tổng kết >= 4.0
//    public String ketQua(DangKy dk) {
//        if (dk.getDiemTongKet() == null) {
//            return "Chưa có điểm";
//        }
//        if (Double.parseDouble(dk.getDiemTongKet()) >= 4.0) {
//            return "Đạt";
//        }
//        return "Không đạt";
//    }
}
