/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package project_qldiem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class QLLopKhoa extends javax.swing.JPanel {

    /**
     * Creates new form LopKhoa
     */
    public QLLopKhoa() {
        initComponents();
        boolean chiDoc = !QuyenTruyCap.duocSuaCauTruc();
        btnThemKhoa.setEnabled(!chiDoc); btnSuaKhoa.setEnabled(!chiDoc); btnXoaKhoa.setEnabled(!chiDoc);
        btnThemLop.setEnabled(!chiDoc); btnSuaLop.setEnabled(!chiDoc); btnXoaLop.setEnabled(!chiDoc);
        txtMaKhoa.setEditable(!chiDoc); txtTenKhoa.setEditable(!chiDoc);
        txtMaLop.setEditable(!chiDoc); txtTenLop.setEditable(!chiDoc);
        txtMaNganh.setEditable(!chiDoc); txtMaKhoaHoc.setEditable(!chiDoc);
        tblKhoa.setDefaultEditor(Object.class, null); tblLop.setDefaultEditor(Object.class, null);
        btnThemKhoa.addActionListener(e -> ghiKhoa(false));
        btnSuaKhoa.addActionListener(e -> ghiKhoa(true));
        btnXoaKhoa.addActionListener(e -> xoaKhoa());
        btnLamMoiKhoa.addActionListener(e -> {clearKhoa();taiKhoa();});
        btnTimKiemKhoa.addActionListener(e -> timKhoa());
        txtTimKiemKhoa.addActionListener(e -> timKhoa());
        btnThemLop.addActionListener(e -> ghiLop(false));
        btnSuaLop.addActionListener(e -> ghiLop(true));
        btnXoaLop.addActionListener(e -> xoaLop());
        btnLamMoiLop.addActionListener(e -> {clearLop();taiLop();});
        jTextField5.addActionListener(e -> timLop());
        cboTimKiemLop.addActionListener(e -> timLop());
        tblKhoa.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent e){chonKhoa();}});
        tblLop.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent e){chonLop();}});
        taiKhoa();taiLop();
    }

    private void taiKhoa(){
        DefaultTableModel m=(DefaultTableModel)tblKhoa.getModel();m.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_khoa,ten_khoa FROM khoa ORDER BY ma_khoa");ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2)});}
        catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void timKhoa(){
        DefaultTableModel m=(DefaultTableModel)tblKhoa.getModel();m.setRowCount(0);String q=txtTimKiemKhoa.getText().trim();
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_khoa,ten_khoa FROM khoa WHERE ma_khoa LIKE ? OR ten_khoa LIKE ? ORDER BY ma_khoa")){p.setString(1,"%"+q+"%");p.setString(2,"%"+q+"%");try(ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2)});}}
        catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void ghiKhoa(boolean update){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;
        String id=txtMaKhoa.getText().trim(),name=txtTenKhoa.getText().trim();if(id.isEmpty()||name.isEmpty()){JOptionPane.showMessageDialog(this,"Nhập đầy đủ mã khoa và tên khoa.");return;}
        String sql=update?"UPDATE khoa SET ten_khoa=? WHERE ma_khoa=?":"INSERT INTO khoa(ma_khoa,ten_khoa) VALUES(?,?)";
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(sql)){if(update){p.setString(1,name);p.setString(2,id);if(p.executeUpdate()==0)throw new IllegalArgumentException("Không tìm thấy mã khoa.");}else{p.setString(1,id);p.setString(2,name);p.executeUpdate();}taiKhoa();clearKhoa();}
        catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void xoaKhoa(){if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;int row=tblKhoa.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Chọn khoa cần xóa.");return;}String id=String.valueOf(tblKhoa.getValueAt(tblKhoa.convertRowIndexToModel(row),0));if(JOptionPane.showConfirmDialog(this,"Xóa khoa "+id+"? Khoa đang có ngành sẽ không xóa được.","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM khoa WHERE ma_khoa=?")){p.setString(1,id);p.executeUpdate();taiKhoa();clearKhoa();}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void chonKhoa(){int r=tblKhoa.getSelectedRow();if(r<0)return;r=tblKhoa.convertRowIndexToModel(r);txtMaKhoa.setText(String.valueOf(tblKhoa.getValueAt(r,0)));txtTenKhoa.setText(String.valueOf(tblKhoa.getValueAt(r,1)));}
    private void clearKhoa(){txtMaKhoa.setText("");txtTenKhoa.setText("");txtTimKiemKhoa.setText("");tblKhoa.clearSelection();}
    private void taiLop(){
        DefaultTableModel m=(DefaultTableModel)tblLop.getModel();m.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_lop,ten_lop,ma_nganh,ma_khoa_hoc FROM lop ORDER BY ma_lop");ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4)});}
        catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void timLop(){String[] cols={"ma_lop","ten_lop","ma_nganh","ma_khoa_hoc"};int idx=Math.max(0,Math.min(cboTimKiemLop.getSelectedIndex(),cols.length-1));String q=jTextField5.getText().trim();DefaultTableModel m=(DefaultTableModel)tblLop.getModel();m.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_lop,ten_lop,ma_nganh,ma_khoa_hoc FROM lop WHERE "+cols[idx]+" LIKE ? ORDER BY ma_lop")){p.setString(1,"%"+q+"%");try(ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4)});}}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void ghiLop(boolean update){if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;String id=txtMaLop.getText().trim(),name=txtTenLop.getText().trim(),major=txtMaNganh.getText().trim(),cohort=txtMaKhoaHoc.getText().trim();if(id.isEmpty()||name.isEmpty()||major.isEmpty()||cohort.isEmpty()){JOptionPane.showMessageDialog(this,"Nhập đủ mã lớp, tên lớp, mã ngành và mã khóa học.");return;}
        String sql=update?"UPDATE lop SET ten_lop=?,ma_nganh=?,ma_khoa_hoc=? WHERE ma_lop=?":"INSERT INTO lop(ma_lop,ten_lop,ma_nganh,ma_khoa_hoc) VALUES(?,?,?,?)";
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(sql)){if(update){p.setString(1,name);p.setString(2,major);p.setString(3,cohort);p.setString(4,id);if(p.executeUpdate()==0)throw new IllegalArgumentException("Không tìm thấy mã lớp.");}else{p.setString(1,id);p.setString(2,name);p.setString(3,major);p.setString(4,cohort);p.executeUpdate();}taiLop();clearLop();}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void xoaLop(){if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;int r=tblLop.getSelectedRow();if(r<0){JOptionPane.showMessageDialog(this,"Chọn lớp cần xóa.");return;}String id=String.valueOf(tblLop.getValueAt(tblLop.convertRowIndexToModel(r),0));if(JOptionPane.showConfirmDialog(this,"Xóa lớp "+id+"? Lớp đang có sinh viên sẽ không xóa được.","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM lop WHERE ma_lop=?")){p.setString(1,id);p.executeUpdate();taiLop();clearLop();}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void chonLop(){int r=tblLop.getSelectedRow();if(r<0)return;r=tblLop.convertRowIndexToModel(r);txtMaLop.setText(String.valueOf(tblLop.getValueAt(r,0)));txtTenLop.setText(String.valueOf(tblLop.getValueAt(r,1)));txtMaNganh.setText(String.valueOf(tblLop.getValueAt(r,2)));txtMaKhoaHoc.setText(String.valueOf(tblLop.getValueAt(r,3)));}
    private void clearLop(){txtMaLop.setText("");txtTenLop.setText("");txtMaNganh.setText("");txtMaKhoaHoc.setText("");jTextField5.setText("");tblLop.clearSelection();}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKhoa = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtTimKiemKhoa = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtMaKhoa = new javax.swing.JTextField();
        txtTenKhoa = new javax.swing.JTextField();
        btnThemKhoa = new javax.swing.JButton();
        btnSuaKhoa = new javax.swing.JButton();
        btnXoaKhoa = new javax.swing.JButton();
        btnLamMoiKhoa = new javax.swing.JButton();
        btnTimKiemKhoa = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblLop = new javax.swing.JTable();
        cboTimKiemLop = new javax.swing.JComboBox<>();
        roundPanel1 = new project_qldiem.RoundPanel();
        btnThemLop = new javax.swing.JButton();
        btnSuaLop = new javax.swing.JButton();
        btnLamMoiLop = new javax.swing.JButton();
        btnXoaLop = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtTenLop = new javax.swing.JTextField();
        txtMaLop = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtMaNganh = new javax.swing.JTextField();
        txtMaKhoaHoc = new javax.swing.JTextField();

        setBackground(new java.awt.Color(241, 245, 249));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel1.setPreferredSize(new java.awt.Dimension(411, 565));

        tblKhoa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblKhoa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Mã khoa", "Tên khoa"
            }
        ));
        jScrollPane1.setViewportView(tblKhoa);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("DANH SÁCH KHOA");

        jLabel3.setText("Tìm kiếm");

        jLabel4.setText("Mã khoa");

        jLabel5.setText("Tên khoa");

        btnThemKhoa.setBackground(new java.awt.Color(51, 153, 255));
        btnThemKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnThemKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-add-20.png"))); // NOI18N
        btnThemKhoa.setText("Thêm");
        btnThemKhoa.setPreferredSize(new java.awt.Dimension(77, 23));

        btnSuaKhoa.setBackground(new java.awt.Color(51, 153, 255));
        btnSuaKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-sync-20.png"))); // NOI18N
        btnSuaKhoa.setText("Sửa");
        btnSuaKhoa.setPreferredSize(new java.awt.Dimension(77, 23));

        btnXoaKhoa.setBackground(new java.awt.Color(51, 153, 255));
        btnXoaKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoaKhoa.setText("Xóa");
        btnXoaKhoa.setPreferredSize(new java.awt.Dimension(77, 23));

        btnLamMoiKhoa.setBackground(new java.awt.Color(51, 153, 255));
        btnLamMoiKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoiKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        btnLamMoiKhoa.setText("Làm mới");

        btnTimKiemKhoa.setBackground(new java.awt.Color(51, 153, 255));
        btnTimKiemKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiemKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-search-20.png"))); // NOI18N
        btnTimKiemKhoa.setText("Xác nhận");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTenKhoa, javax.swing.GroupLayout.DEFAULT_SIZE, 271, Short.MAX_VALUE)
                                    .addComponent(txtMaKhoa)))
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTimKiemKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnTimKiemKhoa))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnThemKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnSuaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnXoaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnLamMoiKhoa)))
                        .addGap(0, 31, Short.MAX_VALUE)))
                .addGap(12, 12, 12))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTimKiemKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiemKhoa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTenKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnXoaKhoa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSuaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnThemKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLamMoiKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("QUẢN LÝ LỚP & KHOA");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel3.setPreferredSize(new java.awt.Dimension(411, 565));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("DANH SÁCH LỚP");

        jLabel7.setText("Tìm kiếm");

        tblLop.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblLop.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã lớp", "Tên lớp", "Mã ngành", "Mã khóa học"
            }
        ));
        jScrollPane3.setViewportView(tblLop);

        cboTimKiemLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã lớp", "Tên lớp", "Mã ngành", "Mã khóa học", " " }));

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        btnThemLop.setBackground(new java.awt.Color(51, 153, 255));
        btnThemLop.setForeground(new java.awt.Color(255, 255, 255));
        btnThemLop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-add-20.png"))); // NOI18N
        btnThemLop.setText("Thêm");
        btnThemLop.setPreferredSize(new java.awt.Dimension(77, 23));

        btnSuaLop.setBackground(new java.awt.Color(51, 153, 255));
        btnSuaLop.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaLop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-sync-20.png"))); // NOI18N
        btnSuaLop.setText("Sửa");
        btnSuaLop.setPreferredSize(new java.awt.Dimension(77, 23));

        btnLamMoiLop.setBackground(new java.awt.Color(51, 153, 255));
        btnLamMoiLop.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoiLop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        btnLamMoiLop.setText("Làm mới");

        btnXoaLop.setBackground(new java.awt.Color(51, 153, 255));
        btnXoaLop.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaLop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoaLop.setText("Xóa");
        btnXoaLop.setPreferredSize(new java.awt.Dimension(77, 23));

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSuaLop, javax.swing.GroupLayout.DEFAULT_SIZE, 89, Short.MAX_VALUE)
                    .addComponent(btnThemLop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnXoaLop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLamMoiLop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemLop, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaLop, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSuaLop, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoiLop, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setText("Tên lớp");

        jLabel8.setText("Mã lớp");

        jLabel11.setText("Mã khóa học");

        jLabel10.setText("Mã ngành");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTenLop, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(txtMaLop))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtMaNganh, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMaKhoaHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTenLop, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel11)
                            .addComponent(txtMaKhoaHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtMaLop, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10)
                            .addComponent(txtMaNganh, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 51, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cboTimKiemLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 386, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTimKiemLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 376, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 778, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE))
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoiKhoa;
    private javax.swing.JButton btnLamMoiLop;
    private javax.swing.JButton btnSuaKhoa;
    private javax.swing.JButton btnSuaLop;
    private javax.swing.JButton btnThemKhoa;
    private javax.swing.JButton btnThemLop;
    private javax.swing.JButton btnTimKiemKhoa;
    private javax.swing.JButton btnXoaKhoa;
    private javax.swing.JButton btnXoaLop;
    private javax.swing.JComboBox<String> cboTimKiemLop;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField jTextField5;
    private project_qldiem.RoundPanel roundPanel1;
    private javax.swing.JTable tblKhoa;
    private javax.swing.JTable tblLop;
    private javax.swing.JTextField txtMaKhoa;
    private javax.swing.JTextField txtMaKhoaHoc;
    private javax.swing.JTextField txtMaLop;
    private javax.swing.JTextField txtMaNganh;
    private javax.swing.JTextField txtTenKhoa;
    private javax.swing.JTextField txtTenLop;
    private javax.swing.JTextField txtTimKiemKhoa;
    // End of variables declaration//GEN-END:variables
}

