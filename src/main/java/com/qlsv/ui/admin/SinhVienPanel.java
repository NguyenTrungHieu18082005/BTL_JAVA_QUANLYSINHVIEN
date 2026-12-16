/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.qlsv.ui.admin;

import com.qlsv.model.Khoa;
import com.qlsv.model.Lop;
import com.qlsv.model.SinhVien;
import com.qlsv.service.SinhVienService;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
    
/**
 *
 * @author nguyentrunghieu
 */
public class SinhVienPanel extends javax.swing.JPanel {
    
    
    SinhVienService service = new SinhVienService();
    DefaultTableModel model;
    ArrayList<Khoa> dsKhoa = new ArrayList<>();     
    ArrayList<Lop> dsLop = new ArrayList<>();       
    ArrayList<SinhVien> dsSv = new ArrayList<>();   
    boolean dangTaiKhoa = false; // true khi đang đổ dữ liệu vào cboKhoa (bỏ qua sự kiện chọn khoa)
    ArrayList<Lop> dsLopLoc = new ArrayList<>(); // các lớp trong combobox lọc lớp
    boolean dangTaiLoc = false; // true khi code đang nạp 2 combobox lọc

    /**
     * Creates new form HocPhanPanel
     */
    public SinhVienPanel() {
        initComponents();

        
        model = new DefaultTableModel(new Object[][]{},
                new String[]{"Mã SV", "Họ tên", "Khóa", "Ngày sinh", "Lớp", "Khoa", "Email"});
        tblSinhVien.setModel(model);
        tblSinhVien.setDefaultEditor(Object.class, null); // không cho sửa trực tiếp trên bảng

       
        tblSinhVien.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        tblSinhVien.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 38));
        tblSinhVien.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        tblSinhVien.setRowHeight(28);

        
        tblSinhVien.getColumnModel().getColumn(0).setPreferredWidth(90);
        tblSinhVien.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblSinhVien.getColumnModel().getColumn(2).setPreferredWidth(60);
        tblSinhVien.getColumnModel().getColumn(3).setPreferredWidth(110);
        tblSinhVien.getColumnModel().getColumn(4).setPreferredWidth(90);
        tblSinhVien.getColumnModel().getColumn(5).setPreferredWidth(180);
        tblSinhVien.getColumnModel().getColumn(6).setPreferredWidth(230);

        txtEmail.setEditable(false); // email tự sinh, không cho gõ

        loadKhoa();
        loadLocKhoa(); // nạp bộ lọc, đưa về "Tất cả"
        taiBang();
        
    }
    
   
    // Nạp tên khoa vào combobox lọc khoa (gọi sau loadKhoa vì dùng dsKhoa)
    private void loadLocKhoa() {
        dangTaiLoc = true;
        cboLocKhoa.removeAllItems();
        cboLocKhoa.addItem("Tất cả khoa");
        for (Khoa k : dsKhoa) {
            cboLocKhoa.addItem(k.getTenKhoa());
        }
        loadLocLop(""); // chưa chọn khoa nên chỉ có "Tất cả lớp"
    }

    // Nạp các lớp của 1 khoa vào combobox lọc lớp
    private void loadLocLop(String maKhoa) {
        dangTaiLoc = true;
        try {
            dsLopLoc = new ArrayList<>();
            cboLocLop.removeAllItems();
            cboLocLop.addItem("Tất cả lớp");
            if (!maKhoa.equals("")) {
                dsLopLoc = service.layLopTheoKhoa(maKhoa);
                for (Lop l : dsLopLoc) {
                    cboLocLop.addItem(l.getMaLop() + " - " + l.getTenLop());
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải lớp: " + e.getMessage());
        } finally {
            dangTaiLoc = false; // nạp xong
        }
    }

    // Lấy mã khoa đang lọc, rỗng nếu chọn "Tất cả khoa"
    private String layMaKhoaLoc() {
        int viTri = cboLocKhoa.getSelectedIndex();
        if (viTri <= 0) {
            return "";
        }
        return dsKhoa.get(viTri - 1).getMaKhoa(); // trừ 1 vì mục đầu là "Tất cả khoa"
    }

    // Lấy mã lớp đang lọc, rỗng nếu chọn "Tất cả lớp"
    private String layMaLopLoc() {
        int viTri = cboLocLop.getSelectedIndex();
        if (viTri <= 0) {
            return "";
        }
        return dsLopLoc.get(viTri - 1).getMaLop();
    }

    // Lấy sinh viên theo từ khóa + bộ lọc rồi đưa lên bảng
    private void taiBang() {
        try {
            loadBang(service.timKiem(txtSearch.getText().trim(), layMaKhoaLoc(), layMaLopLoc()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    // Đổ TÊN khoa vào cboKhoa, mã giữ trong dsKhoa; xong thì nạp lớp của khoa đầu tiên
    private void loadKhoa() {
        try {
            dangTaiKhoa = true;
            cboKhoa.removeAllItems();
            dsKhoa = service.layDanhSachKhoa();
            for (Khoa k : dsKhoa) {
                cboKhoa.addItem(k.getTenKhoa());
            }
            dangTaiKhoa = false;
            loadLop(layMaKhoa());
        } catch (Exception e) {
            dangTaiKhoa = false;
            JOptionPane.showMessageDialog(this, "Lỗi tải khoa: " + e.getMessage());
        }
    }

    // Đổ các lớp của 1 khoa vào cboLop
    private void loadLop(String maKhoa) {
        try {
            cboLop.removeAllItems();
            dsLop = new ArrayList<>();
            if (maKhoa.equals("")) {
                return;
            }
            dsLop = service.layLopTheoKhoa(maKhoa);
            for (Lop l : dsLop) {
                cboLop.addItem(l.getMaLop() + " - " + l.getTenLop());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải lớp: " + e.getMessage());
        }
    }

    // Lấy MÃ khoa đang chọn
    private String layMaKhoa() {
        int viTri = cboKhoa.getSelectedIndex();
        if (viTri < 0) {
            return "";
        }
        return dsKhoa.get(viTri).getMaKhoa();
    }

    // Lấy MÃ lớp đang chọn
    private String layMaLop() {
        int viTri = cboLop.getSelectedIndex();
        if (viTri < 0) {
            return "";
        }
        return dsLop.get(viTri).getMaLop();
    }

    // Chọn đúng khoa theo mã rồi nạp lại lớp của khoa đó
    private void chonKhoa(String maKhoa) {
        dangTaiKhoa = true;
        for (int i = 0; i < dsKhoa.size(); i++) {
            if (dsKhoa.get(i).getMaKhoa().equals(maKhoa)) {
                cboKhoa.setSelectedIndex(i);
            }
        }
        dangTaiKhoa = false;
        loadLop(maKhoa);
    }

    // Chọn đúng lớp theo mã
    private void chonLop(String maLop) {
        for (int i = 0; i < dsLop.size(); i++) {
            if (dsLop.get(i).getMaLop().equals(maLop)) {
                cboLop.setSelectedIndex(i);
            }
        }
    }

    private String layMatKhau() {
        return new String(txtPassword.getPassword()).trim();
    }

    private void loadBang(ArrayList<SinhVien> ds) {
        dsSv = ds;
        model.setRowCount(0);
        for (SinhVien sv : dsSv) {
            model.addRow(new Object[]{sv.getMaSv(), sv.getHoTen(), sv.getKhoaHoc(), sv.getNgaySinh(),
                sv.getMaLop(), sv.getTenKhoa(), sv.getEmail()});
        }
    }

    // Xóa trắng ô nhập, cho phép nhập mã lại
    private void lamMoi() {
        txtMaSv.setText("");
        txtHoTen.setText("");
        txtKhoaHoc.setText("");
        txtNgaySinh.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtMaSv.setEditable(true);
        if (cboKhoa.getItemCount() > 0) {
            chonKhoa(dsKhoa.get(0).getMaKhoa()); // về khoa đầu tiên + lớp của khoa đó
        }
        tblSinhVien.clearSelection();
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
        txtMaSv = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtKhoaHoc = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        cboLop = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        cboKhoa = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSinhVien = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        cboLocKhoa = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cboLocLop = new javax.swing.JComboBox<>();

        pnlThongTin.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tài Khoản Sinh Viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Helvetica Neue", 1, 24))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel1.setText("Mã SV");

        txtMaSv.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        txtMaSv.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMaSvKeyReleased(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel2.setText("Ngày Sinh");

        txtKhoaHoc.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel3.setText("Họ Tên");

        jLabel4.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel4.setText("Khoá");

        txtHoTen.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N

        cboLop.setFont(new java.awt.Font("Helvetica Neue", 0, 19)); // NOI18N
        cboLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel6.setText("Khoa");

        jLabel7.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel7.setText("Lớp");

        txtNgaySinh.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N

        cboKhoa.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        cboKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboKhoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKhoaActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel8.setText("Email");

        txtEmail.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel9.setText("Password");

        txtPassword.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N

        javax.swing.GroupLayout pnlThongTinLayout = new javax.swing.GroupLayout(pnlThongTin);
        pnlThongTin.setLayout(pnlThongTinLayout);
        pnlThongTinLayout.setHorizontalGroup(
            pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel1)
                        .addComponent(jLabel3))
                    .addComponent(jLabel6)
                    .addComponent(jLabel8))
                .addGap(26, 26, 26)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaSv)
                    .addComponent(txtHoTen)
                    .addComponent(txtEmail)
                    .addComponent(cboKhoa, 0, 534, Short.MAX_VALUE))
                .addGap(88, 88, 88)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThongTinLayout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(28, 28, 28))
                        .addGroup(pnlThongTinLayout.createSequentialGroup()
                            .addComponent(jLabel7)
                            .addGap(60, 60, 60)))
                    .addGroup(pnlThongTinLayout.createSequentialGroup()
                        .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(28, 28, 28)))
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKhoaHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtNgaySinh)
                        .addComponent(cboLop, 0, 308, Short.MAX_VALUE)))
                .addGap(31, 31, 31))
        );
        pnlThongTinLayout.setVerticalGroup(
            pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaSv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4)
                        .addComponent(txtKhoaHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(37, 37, 37)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(pnlThongTinLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(cboLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        btnThem.setFont(new java.awt.Font("Helvetica Neue", 0, 22)); // NOI18N
        btnThem.setText("Thêm");
        btnThem.setPreferredSize(new java.awt.Dimension(130, 40));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setFont(new java.awt.Font("Helvetica Neue", 0, 22)); // NOI18N
        btnSua.setText("Sửa");
        btnSua.setPreferredSize(new java.awt.Dimension(130, 40));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setFont(new java.awt.Font("Helvetica Neue", 0, 22)); // NOI18N
        btnXoa.setText("Xoá");
        btnXoa.setPreferredSize(new java.awt.Dimension(130, 40));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnLamMoi.setFont(new java.awt.Font("Helvetica Neue", 0, 22)); // NOI18N
        btnLamMoi.setText("Làm Mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(130, 40));
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        tblSinhVien.setModel(new javax.swing.table.DefaultTableModel(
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
        tblSinhVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSinhVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSinhVien);

        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        jLabel5.setText("Danh Sách Sinh Viên");

        jLabel10.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel10.setText("Tìm Kiếm");

        txtSearch.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });

        btnSearch.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel11.setText("Khoa");

        cboLocKhoa.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        cboLocKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboLocKhoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLocKhoaActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        jLabel12.setText("Lớp");

        cboLocLop.setFont(new java.awt.Font("Helvetica Neue", 0, 20)); // NOI18N
        cboLocLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboLocLop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLocLopActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(pnlThongTin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnSearch)))
                                .addGap(94, 94, 94)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel11)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(cboLocKhoa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addGap(18, 18, 18)
                                        .addComponent(cboLocLop, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(pnlThongTin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel11)
                        .addComponent(cboLocKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch)
                    .addComponent(jLabel12)
                    .addComponent(cboLocLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        try {
        service.them(txtMaSv.getText().trim(), txtHoTen.getText().trim(), txtKhoaHoc.getText().trim(),
                txtNgaySinh.getText().trim(), layMaKhoa(), layMaLop(), layMatKhau());
        JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công");
        taiBang();
        lamMoi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void tblSinhVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSinhVienMouseClicked
        // TODO add your handling code here:
        int dong = tblSinhVien.getSelectedRow();
        if (dong >= 0) {
            SinhVien sv = dsSv.get(dong);
            txtMaSv.setText(sv.getMaSv());
            txtHoTen.setText(sv.getHoTen());
            txtKhoaHoc.setText(String.valueOf(sv.getKhoaHoc()));
            txtNgaySinh.setText(sv.getNgaySinh());
            txtEmail.setText(sv.getEmail());
            txtPassword.setText(""); // không hiện mật khẩu, để trống = giữ mật khẩu cũ
            chonKhoa(sv.getMaKhoa()); // chọn khoa trước để nạp đúng lớp
            chonLop(sv.getMaLop());
            txtMaSv.setEditable(false); // mã là khóa chính, không cho sửa
        }
    }//GEN-LAST:event_tblSinhVienMouseClicked

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        // TODO add your handling code here:
        try {
        service.sua(txtMaSv.getText().trim(), txtHoTen.getText().trim(), txtKhoaHoc.getText().trim(),
                txtNgaySinh.getText().trim(), layMaKhoa(), layMaLop(), layMatKhau());
        JOptionPane.showMessageDialog(this, "Sửa sinh viên thành công");
        taiBang();
        lamMoi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        String maSv = txtMaSv.getText().trim();
        if (maSv.equals("") || txtMaSv.isEditable()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa trong bảng");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn xóa sinh viên " + maSv + " không?");
        if (chon == JOptionPane.YES_OPTION) {
            try {
                service.xoa(maSv);
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công");
                taiBang();
                lamMoi();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        loadKhoa();
        loadLocKhoa(); // nạp bộ lọc, đưa về "Tất cả"
        lamMoi();
        txtSearch.setText("");
        taiBang();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        lamMoi();
        taiBang();
        if (dsSv.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên nào");
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtMaSvKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaSvKeyReleased
        // TODO add your handling code here:
        String maSv = txtMaSv.getText().trim();
        if (maSv.equals("")) {
            txtEmail.setText("");
        } else {
            txtEmail.setText(service.taoEmail(maSv));
        }
    }//GEN-LAST:event_txtMaSvKeyReleased

    private void cboKhoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKhoaActionPerformed
        // TODO add your handling code here:
        if (dangTaiKhoa) {
            return; // đang đổ dữ liệu, chưa xử lý
        }
        loadLop(layMaKhoa());
    }//GEN-LAST:event_cboKhoaActionPerformed

    private void cboLocLopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLocLopActionPerformed
        if (dangTaiLoc) {
            return; // code đang nạp, không phải người dùng chọn
        }
        lamMoi();
        taiBang();
    }//GEN-LAST:event_cboLocLopActionPerformed

    private void cboLocKhoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLocKhoaActionPerformed
        if (dangTaiLoc) {
            return; // code đang nạp, không phải người dùng chọn
        }
        loadLocLop(layMaKhoaLoc()); // nạp lớp của khoa vừa chọn
        lamMoi();
        taiBang();
    }//GEN-LAST:event_cboLocKhoaActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
        btnSearchActionPerformed(evt);
    }//GEN-LAST:event_txtSearchActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboKhoa;
    private javax.swing.JComboBox<String> cboLocKhoa;
    private javax.swing.JComboBox<String> cboLocLop;
    private javax.swing.JComboBox<String> cboLop;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlThongTin;
    private javax.swing.JTable tblSinhVien;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtKhoaHoc;
    private javax.swing.JTextField txtMaSv;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
