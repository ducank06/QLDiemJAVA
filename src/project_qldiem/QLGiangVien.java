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
public class QLGiangVien extends javax.swing.JPanel {

    /**
     * Creates new form GiangVien
     */
    public QLGiangVien() {
        initComponents();
        boolean admin = QuyenTruyCap.laAdmin();
        btnThem.setEnabled(admin); btnCapNhat.setEnabled(admin); btnXoa.setEnabled(admin); btnNhapExcel.setEnabled(admin);
        txtMaGV.setEditable(admin); txtHoTen.setEditable(admin); txtEmail.setEditable(admin); txtSDT.setEditable(admin);
        btnThem.addActionListener(e -> ghiGiangVien(false));
        btnCapNhat.addActionListener(e -> ghiGiangVien(true));
        btnXoa.addActionListener(e -> xoaGiangVien());
        btnLamMoi.addActionListener(e -> { lamMoi(); taiGiangVien(); });
        btnTimKiem.addActionListener(e -> timGiangVien());
        btnNhapExcel.addActionListener(e -> nhapGiangVien());
        btnXuatExcel.addActionListener(e -> xuatGiangVien());
        taiGiangVien();
    }

    private void taiGiangVien(){
        DefaultTableModel model=(DefaultTableModel)tblGiangVien.getModel();model.setRowCount(0);
        if (!QuyenTruyCap.laAdmin()) return;
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_gv,ho_ten,email,sdt FROM giang_vien ORDER BY ma_gv");ResultSet r=p.executeQuery()){
            while(r.next())model.addRow(new Object[]{r.getString("ma_gv"),r.getString("ho_ten"),r.getString("email"),r.getString("sdt")});
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void timGiangVien(){
        if (!QuyenTruyCap.laAdmin()) return;
        String[] columns={"ma_gv","ho_ten","email","sdt"};int idx=Math.max(0,Math.min(cboTim.getSelectedIndex(),columns.length-1));String q=txtTimKiem.getText().trim();
        DefaultTableModel model=(DefaultTableModel)tblGiangVien.getModel();model.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_gv,ho_ten,email,sdt FROM giang_vien WHERE "+columns[idx]+" LIKE ? ORDER BY ma_gv")){
            p.setString(1,"%"+q+"%");try(ResultSet r=p.executeQuery()){while(r.next())model.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4)});}
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void ghiGiangVien(boolean update){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.laAdmin(), "quản lý giảng viên")) return;
        String id=txtMaGV.getText().trim(),name=txtHoTen.getText().trim(),email=txtEmail.getText().trim(),phone=txtSDT.getText().trim();
        if(id.isEmpty()||name.isEmpty()){JOptionPane.showMessageDialog(this,"Mã giảng viên và họ tên không được để trống.");return;}
        if(!email.isEmpty()&&!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")){JOptionPane.showMessageDialog(this,"Email không hợp lệ.");return;}
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(update?"UPDATE giang_vien SET ho_ten=?,email=?,sdt=? WHERE ma_gv=?":"INSERT INTO giang_vien(ma_gv,ho_ten,email,sdt) VALUES(?,?,?,?)")){
            if(update){p.setString(1,name);p.setString(2,email);p.setString(3,phone);p.setString(4,id);}else{p.setString(1,id);p.setString(2,name);p.setString(3,email);p.setString(4,phone);}
            if(p.executeUpdate()==0&&update)throw new IllegalArgumentException("Không tìm thấy mã giảng viên cần cập nhật.");
            taiGiangVien();lamMoi();
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void xoaGiangVien(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.laAdmin(), "xóa giảng viên")) return;
        int row=tblGiangVien.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Chọn giảng viên cần xóa.");return;}
        String id=String.valueOf(tblGiangVien.getValueAt(tblGiangVien.convertRowIndexToModel(row),0));
        if(JOptionPane.showConfirmDialog(this,"Xóa giảng viên "+id+"? Tài khoản liên kết sẽ bị bỏ liên kết.","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM giang_vien WHERE ma_gv=?")){p.setString(1,id);p.executeUpdate();taiGiangVien();lamMoi();}catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void lamMoi(){txtMaGV.setText("");txtHoTen.setText("");txtEmail.setText("");txtSDT.setText("");txtTimKiem.setText("");tblGiangVien.clearSelection();}
    private void xuatGiangVien(){if(!QuyenTruyCap.choPhep(this,QuyenTruyCap.laAdmin(),"xem danh sách giảng viên"))return;try{java.io.File f=CsvTransfer.chooseSave(this,"DanhSachGiangVien.csv");if(f!=null)CsvTransfer.exportTable(tblGiangVien,f);}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void nhapGiangVien(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.laAdmin(), "nhập giảng viên")) return;
        java.io.File f=CsvTransfer.chooseOpen(this,"Chọn CSV giảng viên");if(f==null)return;
        try{java.util.List<String[]> rows=CsvTransfer.read(f);int start=!rows.isEmpty()&&rows.get(0)[0].equalsIgnoreCase("Mã GV")?1:0;int count=0;
            try(Connection c=KNCSDL.getConnection()){c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("INSERT INTO giang_vien(ma_gv,ho_ten,email,sdt) VALUES(?,?,?,?)")){
                for(int i=start;i<rows.size();i++){String[] r=rows.get(i);if(r.length<4)throw new IllegalArgumentException("Dòng "+(i+1)+" cần đủ 4 cột.");p.setString(1,r[0].trim());p.setString(2,r[1].trim());p.setString(3,r[2].trim());p.setString(4,r[3].trim());p.addBatch();count++;}p.executeBatch();c.commit();
            }catch(Exception e){c.rollback();throw e;}}
            taiGiangVien();JOptionPane.showMessageDialog(this,"Đã nhập "+count+" giảng viên.");
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }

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
        tblGiangVien = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        roundPanel1 = new project_qldiem.RoundPanel();
        btnNhapExcel = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXuatExcel = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        txtMaGV = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        txtTimKiem = new javax.swing.JTextField();
        cboTim = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();

        setBackground(new java.awt.Color(241, 245, 249));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        tblGiangVien.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        tblGiangVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblGiangVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã GV", "Họ tên", "Email", "SĐT"
            }
        ));
        tblGiangVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGiangVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblGiangVien);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 382, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 338, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("QUẢN LÝ GIẢNG VIÊN");

        roundPanel1.setBackground(new java.awt.Color(241, 245, 249));
        roundPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNhapExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnNhapExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnNhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-20.png"))); // NOI18N
        btnNhapExcel.setText("Nhập Excel");
        roundPanel1.add(btnNhapExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 30));

        btnThem.setBackground(new java.awt.Color(51, 153, 255));
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-add-20.png"))); // NOI18N
        btnThem.setText("Thêm mới");
        btnThem.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnThem, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 110, 30));

        btnCapNhat.setBackground(new java.awt.Color(51, 153, 255));
        btnCapNhat.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-sync-20.png"))); // NOI18N
        btnCapNhat.setText("Cập nhật");
        btnCapNhat.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnCapNhat, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 50, 110, 30));

        btnXuatExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnXuatExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-1-20.png"))); // NOI18N
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXuatExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, 110, 30));

        btnXoa.setBackground(new java.awt.Color(51, 153, 255));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 90, 110, 30));

        btnLamMoi.setBackground(new java.awt.Color(51, 153, 255));
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        roundPanel1.add(btnLamMoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 110, 30));

        jPanel2.setBackground(new java.awt.Color(241, 245, 249));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin chi tiết"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(txtMaGV, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 250, 30));
        jPanel2.add(txtSDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 250, 30));

        jLabel2.setText("Mã giáo viên");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, -1));
        jPanel2.add(txtHoTen, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 50, 320, 30));

        jLabel3.setText("Họ và tên");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));

        jLabel5.setText("Số điện thoại");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        jLabel6.setText("Email");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));
        jPanel2.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 110, 320, 30));

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(153, 153, 153));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        cboTim.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã GV", "Họ tên", "Email", "SĐT" }));

        btnTimKiem.setBackground(new java.awt.Color(51, 153, 255));
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-search-20.png"))); // NOI18N
        btnTimKiem.setText("Tìm kiếm");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboTim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnTimKiem))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 673, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 63, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(cboTim, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tblGiangVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGiangVienMouseClicked
        // TODO add your handling code here:
        selectGV();
    }//GEN-LAST:event_tblGiangVienMouseClicked

    private void selectGV() {
        int row = tblGiangVien.getSelectedRow();
        if (row < 0) return;
        txtMaGV.setText(String.valueOf(tblGiangVien.getValueAt(row, 0)));
        txtHoTen.setText(String.valueOf(tblGiangVien.getValueAt(row, 1)));
        txtEmail.setText(String.valueOf(tblGiangVien.getValueAt(row, 2)));
        txtSDT.setText(String.valueOf(tblGiangVien.getValueAt(row, 3)));
    }

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        timGiangVien();
    }//GEN-LAST:event_txtTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnNhapExcel;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.JComboBox<String> cboTim;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private project_qldiem.RoundPanel roundPanel1;
    private javax.swing.JTable tblGiangVien;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaGV;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
