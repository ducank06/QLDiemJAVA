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
public class QLMonHoc extends javax.swing.JPanel {

    /**
     * Creates new form MonHoc
     */
    public QLMonHoc() {
        initComponents();
        boolean chiDoc = !QuyenTruyCap.duocSuaCauTruc();
        btnThemMoi.setEnabled(!chiDoc); btnCapNhat.setEnabled(!chiDoc);
        btnXoa.setEnabled(!chiDoc); btnNhapExcel.setEnabled(!chiDoc);
        jTextField2.setEditable(!chiDoc); jTextField3.setEditable(!chiDoc);
        jTextField4.setEditable(!chiDoc); jTextField5.setEditable(!chiDoc);
        jTextField6.setEditable(!chiDoc); jTextField8.setEditable(!chiDoc);
        jTextField9.setEditable(!chiDoc);
        tblMonHoc.setDefaultEditor(Object.class, null);
        btnThemMoi.addActionListener(e -> ghiMonHoc(false));
        btnCapNhat.addActionListener(e -> ghiMonHoc(true));
        btnXoa.addActionListener(e -> xoaMonHoc());
        btnLamMoi.addActionListener(e -> {lamMoi();taiMonHoc();});
        jButton1.addActionListener(e -> timMonHoc());
        btnNhapExcel.addActionListener(e -> nhapMonHoc());
        btnXuatExcel.addActionListener(e -> xuatMonHoc());
        taiMonHoc();
    }

    private void taiMonHoc(){
        DefaultTableModel m=(DefaultTableModel)tblMonHoc.getModel();m.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_mon,ten_mon,so_tin_chi,tong_so_buoi,trong_so_cc,trong_so_gk,trong_so_ck FROM mon_hoc ORDER BY ma_mon");ResultSet r=p.executeQuery()){
            while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2),r.getInt(3),r.getInt(4),r.getInt(5),r.getInt(6),r.getInt(7)});
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void timMonHoc(){
        String[] columns={"ma_mon","ten_mon","so_tin_chi","tong_so_buoi"};int idx=Math.max(0,Math.min(jComboBox1.getSelectedIndex(),columns.length-1));String q=jTextField1.getText().trim();
        DefaultTableModel m=(DefaultTableModel)tblMonHoc.getModel();m.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_mon,ten_mon,so_tin_chi,tong_so_buoi,trong_so_cc,trong_so_gk,trong_so_ck FROM mon_hoc WHERE "+columns[idx]+" LIKE ? ORDER BY ma_mon")){
            p.setString(1,"%"+q+"%");try(ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2),r.getInt(3),r.getInt(4),r.getInt(5),r.getInt(6),r.getInt(7)});}
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void ghiMonHoc(boolean update){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;
        String id=jTextField2.getText().trim(),name=jTextField5.getText().trim();
        try{
            if(id.isEmpty()||name.isEmpty())throw new IllegalArgumentException("Mã môn và tên môn không được để trống.");
            int credits=Integer.parseInt(jTextField8.getText().trim()),sessions=Integer.parseInt(jTextField9.getText().trim());
            int cc=Integer.parseInt(jTextField3.getText().trim()),gk=Integer.parseInt(jTextField4.getText().trim()),ck=Integer.parseInt(jTextField6.getText().trim());
            if(credits<=0||sessions<=0)throw new IllegalArgumentException("Số tín chỉ và tổng số buổi phải lớn hơn 0.");
            if(cc<0||gk<0||ck<0||cc+gk+ck!=100)throw new IllegalArgumentException("Tổng trọng số chuyên cần, giữa kỳ và cuối kỳ phải bằng 100%.");
            String sql=update?"UPDATE mon_hoc SET ten_mon=?,so_tin_chi=?,tong_so_buoi=?,trong_so_cc=?,trong_so_gk=?,trong_so_ck=? WHERE ma_mon=?":"INSERT INTO mon_hoc(ma_mon,ten_mon,so_tin_chi,tong_so_buoi,trong_so_cc,trong_so_gk,trong_so_ck) VALUES(?,?,?,?,?,?,?)";
            try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(sql)){
                if(update){p.setString(1,name);p.setInt(2,credits);p.setInt(3,sessions);p.setInt(4,cc);p.setInt(5,gk);p.setInt(6,ck);p.setString(7,id);if(p.executeUpdate()==0)throw new IllegalArgumentException("Không tìm thấy mã môn cần cập nhật.");}
                else{p.setString(1,id);p.setString(2,name);p.setInt(3,credits);p.setInt(4,sessions);p.setInt(5,cc);p.setInt(6,gk);p.setInt(7,ck);p.executeUpdate();}
            }taiMonHoc();lamMoi();
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void xoaMonHoc(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;
        int row=tblMonHoc.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Chọn môn học cần xóa.");return;}
        String id=String.valueOf(tblMonHoc.getValueAt(tblMonHoc.convertRowIndexToModel(row),0));
        if(JOptionPane.showConfirmDialog(this,"Xóa môn "+id+"? Môn đang dùng trong khung chương trình/lớp học phần sẽ không xóa được.","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM mon_hoc WHERE ma_mon=?")){p.setString(1,id);p.executeUpdate();taiMonHoc();lamMoi();}catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void lamMoi(){jTextField1.setText("");jTextField2.setText("");jTextField3.setText("");jTextField4.setText("");jTextField5.setText("");jTextField6.setText("");jTextField8.setText("");jTextField9.setText("");tblMonHoc.clearSelection();}
    private void xuatMonHoc(){try{java.io.File f=CsvTransfer.chooseSave(this,"DanhSachMonHoc.csv");if(f!=null)CsvTransfer.exportTable(tblMonHoc,f);}catch(Exception e){CsvTransfer.showError(this,e);}}
    private void nhapMonHoc(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaCauTruc(), "thay đổi cấu trúc đào tạo")) return;
        java.io.File f=CsvTransfer.chooseOpen(this,"Chọn CSV môn học");if(f==null)return;
        try{java.util.List<String[]> rows=CsvTransfer.read(f);int start=!rows.isEmpty()&&rows.get(0)[0].equalsIgnoreCase("Mã môn")?1:0;int count=0;
            try(Connection c=KNCSDL.getConnection()){c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("INSERT INTO mon_hoc(ma_mon,ten_mon,so_tin_chi,tong_so_buoi,trong_so_cc,trong_so_gk,trong_so_ck) VALUES(?,?,?,?,?,?,?)")){
                for(int i=start;i<rows.size();i++){String[] r=rows.get(i);if(r.length<7)throw new IllegalArgumentException("Dòng "+(i+1)+" cần đủ 7 cột.");for(int col=0;col<7;col++)r[col]=r[col].trim();p.setString(1,r[0]);p.setString(2,r[1]);for(int col=2;col<7;col++)p.setInt(col+1,Integer.parseInt(r[col]));p.addBatch();count++;}p.executeBatch();c.commit();
            }catch(Exception e){c.rollback();throw e;}}
            taiMonHoc();JOptionPane.showMessageDialog(this,"Đã nhập "+count+" môn học.");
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

        jTextField1 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel11 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tblMonHoc = new javax.swing.JTable();
        jPanel12 = new javax.swing.JPanel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        roundPanel1 = new project_qldiem.RoundPanel();
        btnNhapExcel = new javax.swing.JButton();
        btnThemMoi = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXuatExcel = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(241, 245, 249));
        setPreferredSize(new java.awt.Dimension(902, 621));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(153, 153, 153));
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã môn", "Tên môn", "Số tín chỉ", "Tổng số buổi", " " }));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Trọng số chuyên cần", "Trọng số giữa kì", "Trọng số cuối kì" }));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        tblMonHoc.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        tblMonHoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblMonHoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã môn", "Tên môn", "Số tín chỉ", "Tổng số buổi", "Trọng số chuyên cần", "Trọng số GK", "Trọng số CK"
            }
        ));
        tblMonHoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMonHocMouseClicked(evt);
            }
        });
        jScrollPane11.setViewportView(tblMonHoc);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.DEFAULT_SIZE, 1042, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 348, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.DEFAULT_SIZE, 336, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        jPanel12.setBackground(new java.awt.Color(241, 245, 249));
        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin chi tiết"));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel12.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 130, -1));
        jPanel12.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 130, -1));
        jPanel12.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 180, -1));

        jLabel2.setText("Mã môn");
        jPanel12.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));
        jPanel12.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, 180, -1));

        jLabel3.setText("Tên môn");
        jPanel12.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, -1, -1));

        jLabel4.setText("Trọng số chuyên cần");
        jPanel12.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jLabel5.setText("Trọng số cuối kì");
        jPanel12.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, -1, -1));

        jLabel6.setText("Trọng số giữa kì");
        jPanel12.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, -1, -1));
        jPanel12.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, 160, -1));

        jLabel8.setText("Số tín chỉ");
        jPanel12.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 20, -1, -1));
        jPanel12.add(jTextField8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 40, 160, -1));

        jLabel9.setText("Tổng số buổi");
        jPanel12.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 20, -1, -1));
        jPanel12.add(jTextField9, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 40, 160, -1));

        jButton1.setBackground(new java.awt.Color(51, 153, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-search-20.png"))); // NOI18N
        jButton1.setText("Tìm kiếm");

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("QUẢN LÝ MÔN HỌC");

        roundPanel1.setBackground(new java.awt.Color(241, 245, 249));
        roundPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNhapExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnNhapExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnNhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-20.png"))); // NOI18N
        btnNhapExcel.setText("Nhập Excel");
        roundPanel1.add(btnNhapExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, 30));

        btnThemMoi.setBackground(new java.awt.Color(51, 153, 255));
        btnThemMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnThemMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-add-20.png"))); // NOI18N
        btnThemMoi.setText("Thêm mới");
        btnThemMoi.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnThemMoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 13, 110, 30));

        btnCapNhat.setBackground(new java.awt.Color(51, 153, 255));
        btnCapNhat.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-sync-20.png"))); // NOI18N
        btnCapNhat.setText("Cập nhật");
        btnCapNhat.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnCapNhat, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 13, 120, 30));

        btnXuatExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnXuatExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-1-20.png"))); // NOI18N
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXuatExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 90, 120, 30));

        btnXoa.setBackground(new java.awt.Color(51, 153, 255));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 110, 30));

        btnLamMoi.setBackground(new java.awt.Color(51, 153, 255));
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnLamMoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 120, 30));

        jLabel7.setText("Tìm kiếm");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 772, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton1)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jComboBox2)
                        .addComponent(jButton1)
                        .addComponent(jComboBox1)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        timMonHoc();
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void tblMonHocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMonHocMouseClicked
        // TODO add your handling code here:
        selectMonHoc();
    }//GEN-LAST:event_tblMonHocMouseClicked

    private void selectMonHoc() {
        int row = tblMonHoc.getSelectedRow();
        if (row < 0) return;
        row=tblMonHoc.convertRowIndexToModel(row);
        jTextField2.setText(String.valueOf(tblMonHoc.getValueAt(row,0)));
        jTextField5.setText(String.valueOf(tblMonHoc.getValueAt(row,1)));
        jTextField8.setText(String.valueOf(tblMonHoc.getValueAt(row,2)));
        jTextField9.setText(String.valueOf(tblMonHoc.getValueAt(row,3)));
        jTextField3.setText(String.valueOf(tblMonHoc.getValueAt(row,4)));
        jTextField4.setText(String.valueOf(tblMonHoc.getValueAt(row,5)));
        jTextField6.setText(String.valueOf(tblMonHoc.getValueAt(row,6)));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnNhapExcel;
    private javax.swing.JButton btnThemMoi;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private project_qldiem.RoundPanel roundPanel1;
    private javax.swing.JTable tblMonHoc;
    // End of variables declaration//GEN-END:variables
}

