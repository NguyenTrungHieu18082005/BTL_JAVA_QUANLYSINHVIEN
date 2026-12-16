/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.qlsv.ui.admin;

import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import com.qlsv.model.HocPhan;
import com.qlsv.model.LopHocPhan;
import com.qlsv.service.LopHocPhanService;
    
/**
 *
 * @author nguyentrunghieu
 */
public class LopHocPhanPanel extends javax.swing.JPanel {
    
    
    LopHocPhanService service = new LopHocPhanService();
    DefaultTableModel model;
    ArrayList<HocPhan> dsHocPhan = new ArrayList<>(); // song song với combobox
    ArrayList<LopHocPhan> dsLhp = new ArrayList<>();  // song song với các dòng trong bảng
    boolean dangTaiHocPhan = false; // true khi đang nạp combobox học phần

    /**
     * Creates new form HocPhanPanel
     */
    public LopHocPhanPanel() {
        initComponents();
       // Tạo 7 cột cho bảng (làm TRƯỚC khi chỉnh cột)
        model = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã lớp HP", "Tên lớp HP", "Học phần", "Giảng viên", "Thời gian học", "Sĩ số tối đa", "Đã đăng ký"});
        tblLopHocPhan.setModel(model);
        tblLopHocPhan.setDefaultEditor(Object.class, null); // không cho sửa trực tiếp trên bảng

        // Chữ, chiều cao tiêu đề và dòng
        tblLopHocPhan.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        tblLopHocPhan.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 38));
        tblLopHocPhan.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        tblLopHocPhan.setRowHeight(28);

        // Độ rộng cột (0 = Mã lớp HP, 1 = Tên lớp HP, 2 = Học phần, 3 = Giảng viên,
        //              4 = Thời gian học, 5 = Sĩ số, 6 = Đã ĐK)
        tblLopHocPhan.getColumnModel().getColumn(0).setPreferredWidth(120);
        tblLopHocPhan.getColumnModel().getColumn(1).setPreferredWidth(230);
        tblLopHocPhan.getColumnModel().getColumn(2).setPreferredWidth(170);
        tblLopHocPhan.getColumnModel().getColumn(3).setPreferredWidth(160);
        tblLopHocPhan.getColumnModel().getColumn(4).setPreferredWidth(140);
        tblLopHocPhan.getColumnModel().getColumn(5).setPreferredWidth(100);
        tblLopHocPhan.getColumnModel().getColumn(6).setPreferredWidth(100);

        loadHocPhan();
        loadBang();
        
    }
    
    // Đổ TÊN học phần vào 2 combobox (nhập và lọc), mã giữ trong dsHocPhan
    private void loadHocPhan() {
        dangTaiHocPhan = true; // bắt đầu nạp
        try {
            cboHocPhan.removeAllItems();
            cboLocHocPhan.removeAllItems();
            cboLocHocPhan.addItem("Tất cả học phần");
            dsHocPhan = service.layDanhSachHocPhan();
            for (HocPhan hp : dsHocPhan) {
                cboHocPhan.addItem(hp.getTenHp());
                cboLocHocPhan.addItem(hp.getTenHp());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải học phần: " + e.getMessage());
        } finally {
            dangTaiHocPhan = false; // nạp xong
        }
    }

    // Lấy mã học phần đang lọc, trả về rỗng nếu chọn "Tất cả học phần"
    private String layMaHpLoc() {
        int viTri = cboLocHocPhan.getSelectedIndex();
        if (viTri <= 0) {
            return "";
        }
        return dsHocPhan.get(viTri - 1).getMaHp();
    }

    // Lấy MÃ học phần của mục đang chọn
    private String layMaHp() {
        int viTri = cboHocPhan.getSelectedIndex();
        if (viTri < 0) {
            return "";
        }
        return dsHocPhan.get(viTri).getMaHp();
    }

    // Chọn đúng học phần trong combobox theo mã
    private void chonHocPhan(String maHp) {
        for (int i = 0; i < dsHocPhan.size(); i++) {
            if (dsHocPhan.get(i).getMaHp().equals(maHp)) {
                cboHocPhan.setSelectedIndex(i);
            }
        }
    }

    // Đổ danh sách lớp học phần lên bảng
    private void loadBang() {
        try {
            model.setRowCount(0);
            dsLhp = service.timKiem(txtTimKiem.getText().trim(), layMaHpLoc());
            for (LopHocPhan l : dsLhp) {
                String tenGv = l.getTenGv();
                if (tenGv == null) {
                    tenGv = ""; // chưa có giảng viên thì để trống
                }
                String thoiGian = l.getThoiGianHoc();
                if (thoiGian == null) {
                    thoiGian = ""; // chưa có lịch học thì để trống
                }
                model.addRow(new Object[]{l.getMaLhp(), l.getTenLhp(), l.getTenHp(), tenGv, thoiGian,
                    l.getSiSoToiDa(), l.getDaDangKy()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    // Xóa trắng ô nhập, cho phép nhập mã lại
    private void lamMoi() {
        txtMaLhp.setText("");
        txtTenLhp.setText("");
        txtTenGv.setText("");
        txtThoiGianHoc.setText("");
        txtSiSo.setText("");
        txtMaLhp.setEditable(true);
        if (cboHocPhan.getItemCount() > 0) {
            cboHocPhan.setSelectedIndex(0);
        }
        tblLopHocPhan.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTin = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtMaLhp = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtSiSo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtTenLhp = new javax.swing.JTextField();
        cboHocPhan = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtTenGv = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtThoiGianHoc = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLopHocPhan = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        label = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        labelloc = new javax.swing.JLabel();
        cboLocHocPhan = new javax.swing.JComboBox<>();

        pnlThongTin.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông Tin Lớp Học Phần", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Helvetica Neue", 1, 32))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel1.setText("Mã lớp HP");

        txtMaLhp.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel2.setText("Sĩ số tối đa");

        txtSiSo.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel3.setText("Tên lớp HP");

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel4.setText("Học Phần");

        txtTenLhp.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N

        cboHocPhan.setFont(new java.awt.Font("Helvetica Neue", 0, 22)); // NOI18N
        cboHocPhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel6.setText("Tên Giáo Viên");

        txtTenGv.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        txtTenGv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTenGvActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N
        jLabel7.setText("Thời Gian");

        txtThoiGianHoc.setFont(new java.awt.Font("Helvetica Neue", 0, 28)); // NOI18N

        javax.swing.GroupLayout pnlThongTinLayout = new javax.swing.GroupLayout(pnlThongTin);
        pnlThongTin.setLayout(pnlThongTinLayout);
        pnlThongTinLayout.setHorizontalGroup(
            pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel1)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtMaLhp, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTenLhp, javax.swing.GroupLayout.DEFAULT_SIZE, 322, Short.MAX_VALUE)
                    .addComponent(txtTenGv))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(jLabel7))
                .addGap(28, 28, 28)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtSiSo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboHocPhan, 0, 351, Short.MAX_VALUE)
                    .addComponent(txtThoiGianHoc))
                .addGap(23, 23, 23))
        );
        pnlThongTinLayout.setVerticalGroup(
            pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinLayout.createSequentialGroup()
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtSiSo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlThongTinLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtMaLhp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinLayout.createSequentialGroup()
                        .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTenGv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)
                            .addComponent(txtThoiGianHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinLayout.createSequentialGroup()
                        .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtTenLhp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(cboHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(86, 86, 86))))
        );

        btnThem.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnThem.setText("Thêm");
        btnThem.setPreferredSize(new java.awt.Dimension(130, 40));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnSua.setText("Sửa");
        btnSua.setPreferredSize(new java.awt.Dimension(130, 40));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnXoa.setText("Xoá");
        btnXoa.setPreferredSize(new java.awt.Dimension(130, 40));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jButton4.setText("Làm Mới");
        jButton4.setPreferredSize(new java.awt.Dimension(130, 40));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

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
        tblLopHocPhan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblLopHocPhanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblLopHocPhan);

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 1, 28)); // NOI18N
        jLabel5.setText("Danh Sách Lớp Học Phần");

        label.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        label.setText("Tìm Kiếm");

        txtTimKiem.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        btnTim.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnTim.setText("Search");
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });

        labelloc.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        labelloc.setText("Lọc");

        cboLocHocPhan.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        cboLocHocPhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboLocHocPhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLocHocPhanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(label)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnTim)
                        .addGap(191, 191, 191)
                        .addComponent(labelloc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboLocHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5)
                    .addComponent(pnlThongTin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(71, 71, 71)
                        .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(74, 74, 74)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(pnlThongTin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(47, 47, 47)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTim)
                    .addComponent(labelloc)
                    .addComponent(cboLocHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        try {
        service.them(txtMaLhp.getText().trim(), txtTenLhp.getText().trim(), layMaHp(),
                txtTenGv.getText().trim(), txtThoiGianHoc.getText().trim(), txtSiSo.getText().trim());
        JOptionPane.showMessageDialog(this, "Thêm lớp học phần thành công");
        loadBang();
        lamMoi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void tblLopHocPhanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblLopHocPhanMouseClicked
        // TODO add your handling code here:
        int dong = tblLopHocPhan.getSelectedRow();
        if (dong >= 0) {
            LopHocPhan l = dsLhp.get(dong);
            txtMaLhp.setText(l.getMaLhp());
            txtTenLhp.setText(l.getTenLhp());
            chonHocPhan(l.getMaHp());
            txtTenGv.setText(model.getValueAt(dong, 3).toString());       // cột 3 = Giảng viên (đã đổi null thành "")
            txtThoiGianHoc.setText(model.getValueAt(dong, 4).toString()); // cột 4 = Thời gian học
            txtSiSo.setText(String.valueOf(l.getSiSoToiDa()));
            txtMaLhp.setEditable(false); // mã là khóa chính, không cho sửa
        }
    }//GEN-LAST:event_tblLopHocPhanMouseClicked

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        // TODO add your handling code here:
        try {
        service.sua(txtMaLhp.getText().trim(), txtTenLhp.getText().trim(), layMaHp(),
                txtTenGv.getText().trim(), txtThoiGianHoc.getText().trim(), txtSiSo.getText().trim());
        JOptionPane.showMessageDialog(this, "Sửa lớp học phần thành công");
        loadBang();
        lamMoi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        String maLhp = txtMaLhp.getText().trim();
        if (maLhp.equals("")) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lớp học phần cần xóa trong bảng");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn xóa lớp học phần " + maLhp + " không?");
        if (chon == JOptionPane.YES_OPTION) {
            try {
                service.xoa(maLhp);
                JOptionPane.showMessageDialog(this, "Xóa lớp học phần thành công");
                loadBang();
                lamMoi();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        loadHocPhan();
        lamMoi();
        txtTimKiem.setText(""); // dòng thêm mới
        loadBang();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtTenGvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenGvActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenGvActionPerformed

    private void cboLocHocPhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLocHocPhanActionPerformed
        // TODO add your handling code here:
        if (dangTaiHocPhan) {
          return; // code đang nạp dữ liệu, không phải người dùng chọn
        }
        lamMoi();
        loadBang();
    }//GEN-LAST:event_cboLocHocPhanActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        // TODO add your handling code here:
        lamMoi();
        loadBang();
        if (dsLhp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lớp học phần nào");
        }
    }//GEN-LAST:event_btnTimActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        // TODO add your handling code here:
        btnTimActionPerformed(evt);
    }//GEN-LAST:event_txtTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboHocPhan;
    private javax.swing.JComboBox<String> cboLocHocPhan;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label;
    private javax.swing.JLabel labelloc;
    private javax.swing.JPanel pnlThongTin;
    private javax.swing.JTable tblLopHocPhan;
    private javax.swing.JTextField txtMaLhp;
    private javax.swing.JTextField txtSiSo;
    private javax.swing.JTextField txtTenGv;
    private javax.swing.JTextField txtTenLhp;
    private javax.swing.JTextField txtThoiGianHoc;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
