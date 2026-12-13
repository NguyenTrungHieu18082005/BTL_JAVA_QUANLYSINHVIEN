package com.qlsv.ui.admin;

import com.qlsv.model.DangKy;
import com.qlsv.model.HocPhan;
import com.qlsv.service.DiemService;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.qlsv.service.AuthService;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

/**
 *
 * @author nguyentrunghieu
 */
public class DiemPanel extends javax.swing.JPanel {
    DiemService service = new DiemService();
    DefaultTableModel model;
    ArrayList<HocPhan> dsHocPhan = new ArrayList<>(); // song song với combobox
    ArrayList<DangKy> dsDiem = new ArrayList<>();     // song song với các dòng trong bảng
    DangKy dkDangChon = null;                         // dòng đang chọn (null = chưa chọn)
    boolean dangTaiHocPhan = false;                   // true khi đang đổ combobox -> bỏ qua sự kiện
    /**
     * Creates new form DiemPanel
     */
    public DiemPanel() {
        initComponents();
        setSize(1250, 850);
        // Tạo 9 cột cho bảng (làm TRƯỚC khi chỉnh cột)
        model = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã SV", "Họ tên", "Lớp HP", "CC", "GK", "CK", "Tổng kết", "Người cập nhật", "Ngày cập nhật"});
        tblDiem.setModel(model);
        tblDiem.setDefaultEditor(Object.class, null); // không cho sửa trực tiếp trên bảng

        tblDiem.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        tblDiem.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 32));
        tblDiem.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
        tblDiem.setRowHeight(26);
        tblDiem.getColumnModel().getColumn(1).setPreferredWidth(180); // Họ tên
        tblDiem.getColumnModel().getColumn(2).setPreferredWidth(110); // Lớp HP
        tblDiem.getColumnModel().getColumn(8).setPreferredWidth(140); // Ngày cập nhật

        // 3 ô này chỉ để xem
        txtMaSv.setEditable(false);
        txtHoTen.setEditable(false);
        txtNguoiCapNhat.setEditable(false);

        loadHocPhan();
        loadBang();
    }
    
    // Đổ "mã - tên" học phần vào combobox, mã giữ trong dsHocPhan
    private void loadHocPhan() {
        try {
            dangTaiHocPhan = true;
            cboHocPhan.removeAllItems();
            dsHocPhan = service.layDanhSachHocPhan();
            for (HocPhan hp : dsHocPhan) {
                cboHocPhan.addItem(hp.getMaHp() + " - " + hp.getTenHp());
            }
            dangTaiHocPhan = false;
        } catch (Exception e) {
            dangTaiHocPhan = false;
            JOptionPane.showMessageDialog(this, "Lỗi tải học phần: " + e.getMessage());
        }
    }

    // Lấy MÃ học phần đang chọn
    private String layMaHp() {
        int viTri = cboHocPhan.getSelectedIndex();
        if (viTri < 0) {
            return "";
        }
        return dsHocPhan.get(viTri).getMaHp();
    }
    
    private String nguoiCN(){
        String nguoiCn =  AuthService.taiKhoanHienTai.getMaGv() + '-' + AuthService.taiKhoanHienTai.getHoTen();
        return nguoiCn;
        }

    // Đổi null thành "" để hiện lên bảng / ô nhập
    private String khongNull(String s) {
        if (s == null) {
            return "";
        }
        return s;
    }

    // Đổ danh sách SV của học phần đang chọn lên bảng
    private void loadBang() {
        try {
            model.setRowCount(0);
            dsDiem = new ArrayList<>();
            String maHp = layMaHp();
            if (maHp.equals("")) {
                return; // chưa có học phần nào
            }
            
//            String nguoiCn = nguoiCN();
//            if(nguoiCn == null){
//                JOptionPane.showMessageDialog(this, "Đăng Nhập Tài Khoản admin mới được cập nhật điểm" );
//                return ;
//            }
            
            
            dsDiem = service.layDiemTheoHocPhan(maHp);
            for (DangKy dk : dsDiem) {
                String nguoiCn = "";
                if (dk.getNguoiCapNhat() != null) {
                    nguoiCn = dk.getNguoiCapNhat() + " - " + khongNull(dk.getTenNguoiCapNhat());
                }
                model.addRow(new Object[]{dk.getMaSv(), dk.getHoTen(), dk.getMaLhp(),
                    dk.getDiemCc(), dk.getDiemGk(), dk.getDiemCk(), dk.getDiemTongKet(),
                    nguoiCn, dk.getNgayCapNhat()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải điểm: " + e.getMessage());
        }
    }

    // Xóa trắng phần "Sinh viên đang chọn"
    private void lamMoi() {
        dkDangChon = null;
        txtMaSv.setText("");
        txtHoTen.setText("");
        txtNguoiCapNhat.setText("");
        txtDiemCc.setText("");
        txtDiemGk.setText("");
        txtDiemCk.setText("");
        lblTongKet.setText("Tổng kết: --");
        tblDiem.clearSelection();
    }

    // Tính lại tổng kết mỗi khi gõ điểm (chỉ để xem, chưa lưu)
    private void capNhatTongKet() {
        String tong = service.tinhTongKet(txtDiemCc.getText(), txtDiemGk.getText(), txtDiemCk.getText());
        if (tong.equals("")) {
            lblTongKet.setText("Tổng kết: --");
        } else {
            lblTongKet.setText("Tổng kết: " + tong);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboHocPhan = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDiem = new javax.swing.JTable();
        pnlSinhVien = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtMaSv = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtNguoiCapNhat = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblTongKet = new javax.swing.JLabel();
        txtDiemCk = new javax.swing.JTextField();
        txtDiemGk = new javax.swing.JTextField();
        txtDiemCc = new javax.swing.JTextField();
        btnLuuDiem = new javax.swing.JButton();
        btnXoaDiem = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel1.setText("Học phần");

        cboHocPhan.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        cboHocPhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboHocPhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboHocPhanActionPerformed(evt);
            }
        });

        tblDiem.setModel(new javax.swing.table.DefaultTableModel(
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
        tblDiem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDiemMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDiem);

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel2.setText("Mã SV");

        txtMaSv.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtMaSv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaSvActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel3.setText(" Họ tên SV");

        txtHoTen.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtHoTen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHoTenActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel4.setText("Người Cập Nhật");

        txtNguoiCapNhat.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel5.setText("Chuyên Cần:");

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel6.setText("Giữa Kỳ:");

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel7.setText("Cuối Kỳ:");

        lblTongKet.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        lblTongKet.setText("Tổng Kết");
        lblTongKet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                lblTongKetKeyReleased(evt);
            }
        });

        txtDiemCk.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtDiemCk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDiemCkKeyReleased(evt);
            }
        });

        txtDiemGk.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtDiemGk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiemGkActionPerformed(evt);
            }
        });
        txtDiemGk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDiemGkKeyReleased(evt);
            }
        });

        txtDiemCc.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        txtDiemCc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiemCcActionPerformed(evt);
            }
        });
        txtDiemCc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDiemCcKeyReleased(evt);
            }
        });

        btnLuuDiem.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnLuuDiem.setText("Lưu Điểm");
        btnLuuDiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuDiemActionPerformed(evt);
            }
        });

        btnXoaDiem.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnXoaDiem.setText("Xoá Điểm");
        btnXoaDiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaDiemActionPerformed(evt);
            }
        });

        btnLamMoi.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSinhVienLayout = new javax.swing.GroupLayout(pnlSinhVien);
        pnlSinhVien.setLayout(pnlSinhVienLayout);
        pnlSinhVienLayout.setHorizontalGroup(
            pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSinhVienLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSinhVienLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtDiemCc, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSinhVienLayout.createSequentialGroup()
                        .addGap(115, 115, 115)
                        .addComponent(btnLuuDiem)))
                .addGroup(pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSinhVienLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDiemGk, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(jLabel7))
                    .addGroup(pnlSinhVienLayout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(btnXoaDiem)
                        .addGap(135, 135, 135)
                        .addComponent(btnLamMoi)))
                .addGap(75, 75, 75)
                .addComponent(txtDiemCk, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTongKet)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlSinhVienLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMaSv, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNguoiCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        pnlSinhVienLayout.setVerticalGroup(
            pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSinhVienLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaSv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtNguoiCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDiemCc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(txtDiemGk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txtDiemCk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTongKet))
                .addGap(42, 42, 42)
                .addGroup(pnlSinhVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLuuDiem)
                    .addComponent(btnXoaDiem)
                    .addComponent(btnLamMoi))
                .addContainerGap(105, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(cboHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnlSinhVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1202, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboHocPhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(pnlSinhVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtDiemGkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiemGkActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiemGkActionPerformed

    private void lblTongKetKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_lblTongKetKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_lblTongKetKeyReleased

    private void txtDiemCcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiemCcActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiemCcActionPerformed

    private void txtMaSvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSvActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSvActionPerformed

    private void txtHoTenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoTenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoTenActionPerformed

    private void cboHocPhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboHocPhanActionPerformed
        // TODO add your handling code here:
        if (dangTaiHocPhan) {
        return; // đang đổ combobox, chưa chọn thật
        }
        lamMoi();
        loadBang();
    }//GEN-LAST:event_cboHocPhanActionPerformed

    private void tblDiemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDiemMouseClicked
        // TODO add your handling code here:
        int dong = tblDiem.getSelectedRow();
        if (dong >= 0) {
            dkDangChon = dsDiem.get(dong);
            txtMaSv.setText(dkDangChon.getMaSv());
            txtHoTen.setText(dkDangChon.getHoTen());
            txtNguoiCapNhat.setText(model.getValueAt(dong, 7).toString()); // cột 7 = Người cập nhật
            txtDiemCc.setText(khongNull(dkDangChon.getDiemCc()));
            txtDiemGk.setText(khongNull(dkDangChon.getDiemGk()));
            txtDiemCk.setText(khongNull(dkDangChon.getDiemCk()));
            capNhatTongKet();
        }
    }//GEN-LAST:event_tblDiemMouseClicked

    private void txtDiemCcKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDiemCcKeyReleased
        // TODO add your handling code here:
        capNhatTongKet();
    }//GEN-LAST:event_txtDiemCcKeyReleased

    private void txtDiemGkKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDiemGkKeyReleased
        // TODO add your handling code here:
        capNhatTongKet();
    }//GEN-LAST:event_txtDiemGkKeyReleased

    private void txtDiemCkKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDiemCkKeyReleased
        // TODO add your handling code here:
        capNhatTongKet();
    }//GEN-LAST:event_txtDiemCkKeyReleased

    private void btnLuuDiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuDiemActionPerformed
        // TODO add your handling code here:

        if(dkDangChon == null){
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên trong bảng");
        }
        String maCu = dkDangChon.getNguoiCapNhat();   
        String maMoi = AuthService.taiKhoanHienTai.getMaGv();
        
        String cauHoi;
        if (maCu == null) {
            cauHoi = "Lưu điểm với tài khoản " + nguoiCN() + "?";
        } else if (maCu.equals(maMoi)) {
            cauHoi = "Cập nhật lại điểm của " + dkDangChon.getMaSv() + "?";
        } else {
            cauHoi = "Điểm này do " + txtNguoiCapNhat.getText() + " cập nhật lần cuối.\n"
                    + "Bạn sẽ cập nhật bằng tài khoản " + nguoiCN() + ". Xác nhận?";
        }

        int chon = JOptionPane.showConfirmDialog(this, cauHoi);
        if (chon == JOptionPane.YES_OPTION) {
            try {
                service.luuDiem(dkDangChon, txtDiemCc.getText(), txtDiemGk.getText(), txtDiemCk.getText());
                JOptionPane.showMessageDialog(this, "Lưu điểm thành công cho " + dkDangChon.getMaSv());
                loadBang();
                lamMoi();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }//GEN-LAST:event_btnLuuDiemActionPerformed

    private void btnXoaDiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaDiemActionPerformed
        // TODO add your handling code here:
        if (dkDangChon == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên trong bảng");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn xóa điểm của " + dkDangChon.getMaSv() + " không?");
        if (chon == JOptionPane.YES_OPTION) {
            try {
                service.xoaDiem(dkDangChon);
                JOptionPane.showMessageDialog(this, "Đã xóa điểm");
                loadBang();
                lamMoi();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }//GEN-LAST:event_btnXoaDiemActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        lamMoi();
        loadBang();
    }//GEN-LAST:event_btnLamMoiActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLuuDiem;
    private javax.swing.JButton btnXoaDiem;
    private javax.swing.JComboBox<String> cboHocPhan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTongKet;
    private javax.swing.JPanel pnlSinhVien;
    private javax.swing.JTable tblDiem;
    private javax.swing.JTextField txtDiemCc;
    private javax.swing.JTextField txtDiemCk;
    private javax.swing.JTextField txtDiemGk;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaSv;
    private javax.swing.JTextField txtNguoiCapNhat;
    // End of variables declaration//GEN-END:variables
}
