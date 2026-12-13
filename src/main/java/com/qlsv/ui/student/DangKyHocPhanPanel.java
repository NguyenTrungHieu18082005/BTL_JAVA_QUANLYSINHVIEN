/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.qlsv.ui.student;

import com.qlsv.model.DangKy;
import com.qlsv.model.HocPhan;
import com.qlsv.model.LopHocPhan;
import com.qlsv.model.SinhVien;
import com.qlsv.service.AuthService;
import com.qlsv.service.DangKyService;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author nguyentrunghieu
 */
public class DangKyHocPhanPanel extends javax.swing.JPanel {

    DangKyService service = new DangKyService();
    SinhVien sv = AuthService.sinhVienHienTai;          // sinh viên đang đăng nhập
    DefaultTableModel modelHocPhan;                      // bảng 1: học phần
    DefaultTableModel modelLop;                          // bảng 2: lớp của học phần đang chọn
    DefaultTableModel modelDaDk;                         // bảng 3: đã đăng ký
    ArrayList<HocPhan> dsHocPhan = new ArrayList<>();   // song song với các dòng bảng 1
    ArrayList<LopHocPhan> dsLop = new ArrayList<>();    // song song với các dòng bảng 2
    ArrayList<DangKy> dsDaDk = new ArrayList<>();       // song song với các dòng bảng 3
    String maHpDangChon = "";                            // học phần đang chọn ở bảng 1
    /**
     * Creates new form DangKyHocPhanPanel
     */
    public DangKyHocPhanPanel() {
        initComponents();
        setSize(1250, 850);
        

        // Bảng 1: học phần (4 cột)
        modelHocPhan = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã HP", "Tên học phần", "Số TC", "Trạng thái"});
        tblHocPhan.setModel(modelHocPhan);
        chinhBang(tblHocPhan);

        // Bảng 2: lớp học phần của môn đang chọn (5 cột)
        modelLop = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã lớp HP", "Giảng viên", "Thời gian học", "Sĩ số", "Trạng thái"});
        tblLopHocPhan.setModel(modelLop);
        chinhBang(tblLopHocPhan);

        // Bảng 3: đã đăng ký (5 cột, giữ nguyên như cũ)
        modelDaDk = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã lớp HP", "Học phần", "Số TC", "Thời gian đăng ký", "Hủy"});
        tblDaDangKy.setModel(modelDaDk);
        chinhBang(tblDaDangKy);

        lblTieuDe.setText("Học phần khoa " + sv.getTenKhoa());
        lblLop.setText("Lớp học phần");
        loadDuLieu();
        hienBangLop(false); // lúc đầu chưa chọn học phần nên ẩn bảng lớp
    }
    
        
    private void chinhBang(JTable bang) {
        bang.setDefaultEditor(Object.class, null); // không cho sửa trực tiếp trên bảng
        bang.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        bang.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 32));
        bang.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
        bang.setRowHeight(26);
    }

    // Tải lại bảng học phần, bảng đã đăng ký và tổng tín chỉ
    private void loadDuLieu() {
        try {
            // Tải bảng đã đăng ký trước để biết trạng thái của từng học phần
            dsDaDk = service.layDaDangKy(sv.getMaSv());
            dsHocPhan = service.layHocPhan(sv.getMaKhoa());

            modelHocPhan.setRowCount(0); //xoá hết dòng cũ
            for (HocPhan hp : dsHocPhan) {
                modelHocPhan.addRow(new Object[]{hp.getMaHp(), hp.getTenHp(), hp.getSoTinChi(),
                    service.trangThaiHocPhan(hp, dsDaDk)});
            }

            modelDaDk.setRowCount(0);
            for (DangKy dk : dsDaDk) {
                modelDaDk.addRow(new Object[]{dk.getMaLhp(), dk.getTenHp(), dk.getSoTinChi(),
                    dk.getThoiGianDk(), service.trangThaiHuy(dk.getConLai())});
            }

            lblTongTinChi.setText("Tổng tín chỉ: " + service.tinhTongTinChi(dsDaDk));
            loadLop(); // vẽ lại bảng lớp của học phần đang chọn (nếu có)
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    // Vẽ bảng lớp học phần của học phần đang chọn
    private void loadLop() {
        try {
            modelLop.setRowCount(0);
            dsLop = new ArrayList<>();
            if (maHpDangChon.equals("")) {
                return; // chưa chọn học phần nào thì để trống
            }
            dsLop = service.layLopTheoHocPhan(maHpDangChon);
            for (LopHocPhan l : dsLop) {
                modelLop.addRow(new Object[]{l.getMaLhp(), l.getTenGv(), l.getThoiGianHoc(),
                    l.getDaDangKy() + "/" + l.getSiSoToiDa(), service.trangThaiLop(l, dsDaDk)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải lớp học phần: " + e.getMessage());
        }
    }

    // Ẩn/hiện khu vực lớp học phần (label + bảng lớp + nút Đăng ký)
    private void hienBangLop(boolean hien) {
        lblLop.setVisible(hien);
//        scrLopHocPhan.setVisible(hien); // khung cuộn chứa tblLopHocPhan
        btnDangKy.setVisible(hien);
        revalidate(); // tính lại bố cục
        repaint();    // vẽ lại màn hình
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTieuDe = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblHocPhan = new javax.swing.JTable();
        btnDangKy = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnHuyDangKy = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDaDangKy = new javax.swing.JTable();
        lblTongTinChi = new javax.swing.JLabel();
        lblLop = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblLopHocPhan = new javax.swing.JTable();

        lblTieuDe.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        lblTieuDe.setText("Học phần");

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel2.setText("Lớp học phần đã Đăng Ký");

        tblHocPhan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblHocPhan.setSize(new java.awt.Dimension(550, 80));
        tblHocPhan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHocPhanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblHocPhan);

        btnDangKy.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        btnDangKy.setText("Đăng Ký");
        btnDangKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangKyActionPerformed(evt);
            }
        });

        btnLamMoi.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        btnHuyDangKy.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        btnHuyDangKy.setText("Huỷ Đăng Ký");
        btnHuyDangKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyDangKyActionPerformed(evt);
            }
        });

        tblDaDangKy.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblDaDangKy);

        lblTongTinChi.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        lblTongTinChi.setText("Tổng Tín Chỉ : 0");

        lblLop.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        lblLop.setText("Các Lớp Thuộc Học Phần");

        tblLopHocPhan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblLopHocPhan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnHuyDangKy)
                                        .addGap(193, 193, 193)
                                        .addComponent(lblTongTinChi))
                                    .addComponent(jLabel2)
                                    .addComponent(lblTieuDe)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(672, 672, 672)
                                        .addComponent(btnDangKy)
                                        .addGap(31, 31, 31)
                                        .addComponent(btnLamMoi)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap(377, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblLop)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1051, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTieuDe)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblLop)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDangKy)
                    .addComponent(btnLamMoi))
                .addGap(9, 9, 9)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHuyDangKy)
                    .addComponent(lblTongTinChi))
                .addGap(100, 100, 100))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDangKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangKyActionPerformed
        // TODO add your handling code here:
        int dong = tblLopHocPhan.getSelectedRow();
        LopHocPhan lhp = null;
        if (dong >= 0) {
            lhp = dsLop.get(dong);
        }
        try {
            service.dangKy(sv.getMaSv(), lhp);
            JOptionPane.showMessageDialog(this, "Đăng ký lớp " + lhp.getMaLhp() + " thành công."
                    + "\nBạn có 2 phút để hủy nếu chọn nhầm.");
            loadDuLieu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnDangKyActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        loadDuLieu();
        
        
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnHuyDangKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyDangKyActionPerformed
        // TODO add your handling code here:
        int dong = tblDaDangKy.getSelectedRow();
        if (dong < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn học phần cần hủy ở bảng dưới");
            return;
        }
        DangKy dk = dsDaDk.get(dong);
        int chon = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn hủy lớp " + dk.getMaLhp() + " không?");
        if (chon == JOptionPane.YES_OPTION) {
            try {
                service.huy(sv.getMaSv(), dk);
                JOptionPane.showMessageDialog(this, "Hủy đăng ký thành công");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
            loadDuLieu(); // tải lại dù thành công hay không (để cập nhật cột Hủy)
        }
    }//GEN-LAST:event_btnHuyDangKyActionPerformed

    private void tblHocPhanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHocPhanMouseClicked
        // TODO add your handling code here:
        int dong = tblHocPhan.getSelectedRow();
        if (dong >= 0) {
            HocPhan hp = dsHocPhan.get(dong);
            maHpDangChon = hp.getMaHp();
            lblLop.setText("Lớp học phần của môn " + hp.getTenHp());
            loadLop();
            hienBangLop(true); // hiện bảng lớp của môn vừa chọn
            if (dsLop.size() == 0) {
                JOptionPane.showMessageDialog(this, "Học phần này chưa mở lớp nào");
            }
        }
    }//GEN-LAST:event_tblHocPhanMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangKy;
    private javax.swing.JButton btnHuyDangKy;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblLop;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblTongTinChi;
    private javax.swing.JTable tblDaDangKy;
    private javax.swing.JTable tblHocPhan;
    private javax.swing.JTable tblLopHocPhan;
    // End of variables declaration//GEN-END:variables
}
