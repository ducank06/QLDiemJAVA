/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package project_qldiem;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class QLSinhVien extends javax.swing.JPanel {
    private boolean dangNapDanhSachLop;

    /**
     * Creates new form HocSinh
     */
    public QLSinhVien() {
        initComponents();
        boolean chiDoc = !QuyenTruyCap.duocSuaSinhVien();
        btnThem.setEnabled(!chiDoc);
        btnCapNhat.setEnabled(!chiDoc);
        btnXoa.setEnabled(!chiDoc);
        btnNhapExcel.setEnabled(!chiDoc);
        txtMaSV.setEditable(!chiDoc);
        txtHoTen.setEditable(!chiDoc);
        txtNgaySinh.setEditable(!chiDoc);
        txtDiaChi.setEditable(!chiDoc);
        txtSDT.setEditable(!chiDoc);
        txtEmail.setEditable(!chiDoc);
        cboLop.setEnabled(!chiDoc);
        cboTrangThai.setEnabled(!chiDoc);
        rdoNam.setEnabled(!chiDoc);
        rdoNu.setEnabled(!chiDoc);
        tblSinhVien.setDefaultEditor(Object.class, null);
        btnCapNhat.addActionListener(e -> CapNhatSV());
        btnXoa.addActionListener(e -> XoaSV());
        btnTimKiem.addActionListener(e -> timSV());
        jButton1.addActionListener(e -> { txtTimKiem.setText(""); cboLocLop.setSelectedIndex(0); clearSV(); loadSV(); });
        btnXuatExcel.addActionListener(e -> xuatSV());
        btnNhapExcel.addActionListener(e -> nhapSV());
        cboLocLop.addActionListener(e -> { if(!dangNapDanhSachLop)loadSV(); });
        loadLop();
        loadSV();
    }
    private void execute(String sql,String value){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        try(Connection c=KNCSDL.getConnection();
                PreparedStatement p=c.prepareStatement(sql)){p.setString(1,value);p.executeUpdate();
        }catch(Exception e){showError(e);}}
    
    private String required(JTextField f,String label){
        String v=f.getText().trim();
        if(v.isEmpty())throw new IllegalArgumentException(label+" không được để trống.");return v;}

    private String required(javax.swing.JComboBox<?> combo,String label){
        Object value=combo.getSelectedItem();
        if(value==null||value.toString().trim().isEmpty())
            throw new IllegalArgumentException(label+" không được để trống.");
        return value.toString().trim();
    }
    
    private String str(Object x){return x==null?"":x.toString();}
    
    private void warn(String s){JOptionPane.showMessageDialog(this,s,"Thông báo",JOptionPane.WARNING_MESSAGE);}
    
    private void showError(Exception e){JOptionPane.showMessageDialog(this,e.getMessage(),"Không thể thực hiện thao tác",JOptionPane.ERROR_MESSAGE);}

    private void loadSV() {
        DefaultTableModel m=(DefaultTableModel)tblSinhVien.getModel(); 
        m.setRowCount(0);
        String sql="SELECT ma_sv,ho_ten,gioi_tinh,ngay_sinh,email,sdt,dia_chi,ma_lop,trang_thai FROM sinh_vien WHERE 1=1";
        Object selectedClass=cboLocLop.getSelectedItem();
        if(selectedClass!=null&&!"Tất cả lớp".equals(selectedClass)) sql+=" AND ma_lop=?";
        sql+=" ORDER BY ma_sv";
        try(Connection c=KNCSDL.getConnection();
            PreparedStatement p=c.prepareStatement(sql)){
            if(selectedClass!=null&&!"Tất cả lớp".equals(selectedClass))p.setString(1,selectedClass.toString());
            try(ResultSet r=p.executeQuery()){
            while(r.next())m.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getDate(4),
                r.getString(5),r.getString(6),r.getString(7),r.getString(8),r.getString(9)});
            }
        }catch(Exception e){showError(e);}
    }
    private void loadLop(){
        dangNapDanhSachLop=true;
        try(Connection c=KNCSDL.getConnection(); PreparedStatement p=c.prepareStatement("SELECT ma_lop FROM lop ORDER BY ma_lop"); ResultSet r=p.executeQuery()){
            cboLop.removeAllItems(); cboLocLop.removeAllItems(); cboLocLop.addItem("Tất cả lớp");
            while(r.next()){String id=r.getString(1);cboLop.addItem(id);cboLocLop.addItem(id);}
        }catch(Exception e){showError(e);}finally{dangNapDanhSachLop=false;}
    }
    private void timSV(){
        String[] columns={"ma_sv","ho_ten","gioi_tinh"}; int index=Math.max(0,Math.min(cboTieuChiTim.getSelectedIndex(),columns.length-1));
        String keyword=txtTimKiem.getText().trim(); String sql="SELECT ma_sv,ho_ten,gioi_tinh,ngay_sinh,email,sdt,dia_chi,ma_lop,trang_thai FROM sinh_vien WHERE "+columns[index]+" LIKE ?";
        Object selectedClass=cboLocLop.getSelectedItem(); if(selectedClass!=null&&!"Tất cả lớp".equals(selectedClass))sql+=" AND ma_lop=?"; sql+=" ORDER BY ma_sv";
        DefaultTableModel model=(DefaultTableModel)tblSinhVien.getModel();model.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,"%"+keyword+"%");if(selectedClass!=null&&!"Tất cả lớp".equals(selectedClass))p.setString(2,selectedClass.toString());
            try(ResultSet r=p.executeQuery()){while(r.next())model.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getDate(4),r.getString(5),r.getString(6),r.getString(7),r.getString(8),r.getString(9)});}
        }catch(Exception e){showError(e);}
    }
    private void xuatSV(){try{java.io.File f=CsvTransfer.chooseSave(this,"DanhSachSinhVien.csv");if(f!=null)CsvTransfer.exportTable(tblSinhVien,f);}catch(Exception e){showError(e);}}
    private void nhapSV(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        java.io.File file=CsvTransfer.chooseOpen(this,"Chọn CSV sinh viên");if(file==null)return;
        try{java.util.List<String[]> rows=CsvTransfer.read(file);int start=rows.size()>0&&rows.get(0)[0].equalsIgnoreCase("Mã SV")?1:0;int count=0;
            try(Connection c=KNCSDL.getConnection()){
                c.setAutoCommit(false);
                try(PreparedStatement p=c.prepareStatement("INSERT INTO sinh_vien(ma_sv,ho_ten,gioi_tinh,ngay_sinh,email,sdt,dia_chi,ma_lop,trang_thai) VALUES(?,?,?,?,?,?,?,?,?)")){
                    for(int i=start;i<rows.size();i++){String[] row=rows.get(i);if(row.length<9)throw new IllegalArgumentException("Dòng "+(i+1)+" cần đủ 9 cột.");
                        p.setString(1,row[0].trim());p.setString(2,row[1].trim());p.setString(3,row[2].trim().toUpperCase(java.util.Locale.ROOT));p.setDate(4,row[3].trim().isEmpty()?null:Date.valueOf(row[3].trim()));p.setString(5,row[4].trim());p.setString(6,row[5].trim());p.setString(7,row[6].trim());p.setString(8,row[7].trim());p.setString(9,row[8].trim().toUpperCase(java.util.Locale.ROOT));p.addBatch();count++;}
                    p.executeBatch();c.commit();
                }catch(Exception e){c.rollback();throw e;}
            }loadLop();loadSV();JOptionPane.showMessageDialog(this,"Đã nhập "+count+" sinh viên.");
        }catch(Exception e){showError(e);}
    }
    private void ThemSV(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        String sql="INSERT INTO sinh_vien(ma_sv,ho_ten,ngay_sinh,gioi_tinh,email,sdt,dia_chi,ma_lop,trang_thai) "
                + "VALUES(?,?,?,?,?,?,?,?,?)";
        SqlSV(sql,false);
    }
    private void CapNhatSV(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        String sql="UPDATE sinh_vien SET ho_ten=?,ngay_sinh=?,gioi_tinh=?,email=?,sdt=?,dia_chi=?,ma_lop=?,trang_thai=? "
                + "WHERE ma_sv=?";
        SqlSV(sql,true);
    }
    private void SqlSV(String sql,boolean update){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        try{
            String id=required(txtMaSV,"Mã sinh viên"),name=required(txtHoTen,"Họ tên"),date=txtNgaySinh.getText().trim();
            String gender = rdoNu.isSelected() ? "NU" : "NAM";
            String phone = txtSDT.getText().trim();
            String email = txtEmail.getText().trim();
            String address = txtDiaChi.getText().trim();
            String clazz = required(cboLop, "Mã lớp");
        String state=String.valueOf(cboTrangThai.getSelectedItem());
            state=state.equals("Bảo lưu")?"BAO_LUU":state.equals("Đã tốt nghiệp")?"TOT_NGHIEP":state.equals("Thôi học")?"THOI_HOC":"DANG_HOC";
            
            if(!email.isEmpty()&&!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
                throw new IllegalArgumentException("Email không đúng định dạng.");
            
            if(!phone.isEmpty()&&!phone.matches("[0-9]{9,15}"))
                throw new IllegalArgumentException("Số điện thoại cần từ 9 đến 15 chữ số.");
            
            Date dob=date.isEmpty()?null:Date.valueOf(date);
            try(Connection c=KNCSDL.getConnection();
                    PreparedStatement p=c.prepareStatement(sql)){
                if(update){p.setString(1,name);
                p.setDate(2, dob);p.setString(3,gender);
                p.setString(4,email);p.setString(5,phone);
                p.setString(6,address);p.setString(7,clazz);
                p.setString(8,state);p.setString(9,id);}
                else{p.setString(1,id);p.setString(2,name);p.setDate(3,dob);p.setString(4,gender);
                p.setString(5,email);p.setString(6,phone);p.setString(7,address);
                p.setString(8,clazz);p.setString(9,state);}
                p.executeUpdate();
            }loadSV();
            clearSV();
        }catch(Exception e){showError(e);}
    }
    private void XoaSV(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaSinhVien(), "thay đổi hồ sơ sinh viên")) return;
        int row=tblSinhVien.getSelectedRow();
        String id=row<0?txtMaSV.getText().trim():String.valueOf(tblSinhVien.getValueAt(tblSinhVien.convertRowIndexToModel(row),0));
        if(id.isEmpty()){warn("Chọn sinh viên cần xóa.");
        return;}
        if(JOptionPane.showConfirmDialog(this,"Xóa sinh viên "+id+"? Các điểm danh/điểm liên quan sẽ bị xóa theo CSDL.","Xác nhận"
                ,JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        execute("DELETE FROM sinh_vien WHERE ma_sv=?",id);
        loadSV();clearSV();
    }
    
    private void clearSV(){
        txtMaSV.setText(""); txtHoTen.setText(""); txtNgaySinh.setText("");
        txtDiaChi.setText(""); txtSDT.setText(""); txtEmail.setText("");
        rdoNam.setSelected(true);
        if(cboLop.getItemCount()>0)cboLop.setSelectedIndex(0);
        cboTrangThai.setSelectedIndex(0);
        tblSinhVien.clearSelection();
    }
    private void selectSV(){
        int r=tblSinhVien.getSelectedRow();
        r=tblSinhVien.convertRowIndexToModel(r);
        txtMaSV.setText(str(tblSinhVien.getValueAt(r,0)));
        txtHoTen.setText(str(tblSinhVien.getValueAt(r,1)));
        rdoNu.setSelected("NU".equals(str(tblSinhVien.getValueAt(r,2))));
        rdoNam.setSelected(!rdoNu.isSelected());
        txtNgaySinh.setText(str(tblSinhVien.getValueAt(r,3)));
        txtEmail.setText(str(tblSinhVien.getValueAt(r,4)));
        txtSDT.setText(str(tblSinhVien.getValueAt(r,5)));
        txtDiaChi.setText(str(tblSinhVien.getValueAt(r,6)));
        cboLop.setSelectedItem(str(tblSinhVien.getValueAt(r,7)));
        String s=str(tblSinhVien.getValueAt(r,8));
        cboTrangThai.setSelectedItem(s.equals("BAO_LUU")?"Bảo lưu":s.equals("TOT_NGHIEP")?"Đã tốt nghiệp":s.equals("THOI_HOC")?"Thôi học":"Đang học");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboTieuChiTim = new javax.swing.JComboBox<>();
        cboLocLop = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSinhVien = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txtMaSV = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtDiaChi = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        rdoNu = new javax.swing.JRadioButton();
        rdoNam = new javax.swing.JRadioButton();
        cboLop = new javax.swing.JComboBox<>();
        cboTrangThai = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        roundPanel1 = new project_qldiem.RoundPanel();
        btnNhapExcel = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXuatExcel = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(241, 245, 249));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("QUẢN LÝ SINH VIÊN");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(153, 153, 153));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        cboTieuChiTim.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã SV", "Họ tên", "Giới tính" }));

        cboLocLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã lớp", " ", " ", " " }));

        btnTimKiem.setBackground(new java.awt.Color(51, 153, 255));
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-search-20.png"))); // NOI18N
        btnTimKiem.setText("Tìm kiếm");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        tblSinhVien.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        tblSinhVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblSinhVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã SV", "Họ tên", "Giới tính", "Ngày sinh", "Email", "Số điện thoại", "Địa chỉ", "Mã lớp", "Trạng thái"
            }
        ));
        tblSinhVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSinhVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSinhVien);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1082, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 372, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        jPanel2.setBackground(new java.awt.Color(241, 245, 249));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin chi tiết"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(txtMaSV, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 130, -1));
        jPanel2.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 180, -1));

        jLabel2.setText("Mã Sinh viên");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));
        jPanel2.add(txtHoTen, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, 180, -1));

        jLabel3.setText("Họ và tên");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, -1, -1));

        jLabel4.setText("Lớp đang học");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jLabel5.setText("Số điện thoại");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, -1, -1));

        jLabel6.setText("Email");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, -1, -1));
        jPanel2.add(txtSDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, 160, -1));

        jLabel7.setText("Địa chỉ");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 70, 100, -1));
        jPanel2.add(txtDiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 90, 160, -1));

        jLabel8.setText("Ngày sinh");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 20, -1, -1));
        jPanel2.add(txtNgaySinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 40, 160, -1));

        jLabel9.setText("Giới tính");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 20, -1, -1));

        buttonGroup1.add(rdoNu);
        rdoNu.setText("Nữ");
        rdoNu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoNuActionPerformed(evt);
            }
        });
        jPanel2.add(rdoNu, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 60, -1, -1));

        buttonGroup1.add(rdoNam);
        rdoNam.setText("Nam");
        rdoNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoNamActionPerformed(evt);
            }
        });
        jPanel2.add(rdoNam, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 40, -1, -1));

        cboLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel2.add(cboLop, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 130, -1));

        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang học", "Bảo lưu", "Đã tốt nghiệp" }));
        jPanel2.add(cboTrangThai, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 40, 160, -1));

        jLabel10.setText("Trạng thái");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, -1, -1));

        roundPanel1.setBackground(new java.awt.Color(241, 245, 249));
        roundPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNhapExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnNhapExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnNhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-20.png"))); // NOI18N
        btnNhapExcel.setText("Nhập Excel");
        roundPanel1.add(btnNhapExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, -1, 30));

        btnThem.setBackground(new java.awt.Color(51, 153, 255));
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-add-20.png"))); // NOI18N
        btnThem.setText("Thêm mới");
        btnThem.setPreferredSize(new java.awt.Dimension(88, 23));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        roundPanel1.add(btnThem, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 110, 30));

        btnCapNhat.setBackground(new java.awt.Color(51, 153, 255));
        btnCapNhat.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-sync-20.png"))); // NOI18N
        btnCapNhat.setText("Cập nhật");
        btnCapNhat.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnCapNhat, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 110, 30));

        btnXuatExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnXuatExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-1-20.png"))); // NOI18N
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXuatExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 110, 30));

        btnXoa.setBackground(new java.awt.Color(51, 153, 255));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(88, 23));
        roundPanel1.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 110, 30));

        jButton1.setBackground(new java.awt.Color(51, 153, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        jButton1.setText("Làm mới");
        roundPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 90, 110, 30));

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
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cboTieuChiTim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cboLocLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnTimKiem))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 836, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTieuChiTim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        timSV();
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void tblSinhVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSinhVienMouseClicked
        // TODO add your handling code here:
        selectSV();
    }//GEN-LAST:event_tblSinhVienMouseClicked

    private void rdoNuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoNuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdoNuActionPerformed

    private void rdoNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoNamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdoNamActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        ThemSV();
    }//GEN-LAST:event_btnThemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnNhapExcel;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cboLocLop;
    private javax.swing.JComboBox<String> cboLop;
    private javax.swing.JComboBox<String> cboTieuChiTim;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNu;
    private project_qldiem.RoundPanel roundPanel1;
    private javax.swing.JTable tblSinhVien;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}

