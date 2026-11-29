/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package project_qldiem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class QLTaiKhoan extends javax.swing.JPanel {

    /**
     * Creates new form HeThong
     */
    public QLTaiKhoan() {
        initComponents();
        cboVaiTro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"GIAO_VU","GIANG_VIEN","ADMIN"}));
        boolean admin = QuyenTruyCap.duocSuaTaiKhoan();
        btnThem.setEnabled(admin); btnCapNhat.setEnabled(admin); btnXoa.setEnabled(admin); btnNhapExcel.setEnabled(admin);
        btnTimKiem.setEnabled(admin); btnXuatExcel.setEnabled(admin); txtTimKiem.setEditable(admin);
        txtTenDN.setEditable(admin); txtMatKhau.setEditable(admin); cboVaiTro.setEnabled(admin); txtMaGV.setEditable(admin);
        loadTK();
    }

    private void loadTK(){
        DefaultTableModel m=(DefaultTableModel)tblTaiKhoan.getModel();
        m.setColumnIdentifiers(new Object[]{"Mã TK", "Tên đăng nhập", "Vai trò", "Mã GV", "Kích hoạt"});
        m.setRowCount(0);
        if (!QuyenTruyCap.duocSuaTaiKhoan()) return;

        String[] cols = {"CAST(ma_tk AS CHAR)", "ten_dn","vai_tro", "COALESCE(ma_gv,'')",
            "CAST(kich_hoat AS CHAR)"};

        int idx = Math.max(0, Math.min(cboTieuChiTim.getSelectedIndex(), cols.length - 1));
        String q = txtTimKiem.getText().trim();

        String sql = "SELECT ma_tk, ten_dn, vai_tro, ma_gv, kich_hoat "
           + "FROM tai_khoan"
           + (q.isEmpty() ? "" : " WHERE " + cols[idx] + " LIKE ?")
           + " ORDER BY ma_tk";

        try (Connection c = KNCSDL.getConnection();
            PreparedStatement p = c.prepareStatement(sql)) {

            if (!q.isEmpty()) {
            p.setString(1, "%" + q + "%");
            }

         try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    m.addRow(new Object[]{
                    r.getInt("ma_tk"),
                    r.getString("ten_dn"),
                    r.getString("vai_tro"),
                       r.getString("ma_gv"),
                       r.getBoolean("kich_hoat") ? "Có" : "Không" });
                }
         }
        } catch (Exception e) {
            showError(e);}
    }
    private void ThemTK(){SqlTK(false);} 
    private void CapNhatTK(){SqlTK(true);}
    private void SqlTK(boolean update){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaTaiKhoan(), "quản lý tài khoản")) return;
        try{String username=required(txtTenDN,"Tên tài khoản"),
                password=new String(txtMatKhau.getPassword()),
                role=required(cboVaiTro,"Vai trò").trim().toUpperCase(java.util.Locale.ROOT),
                teacher=txtMaGV.getText().trim();
            if(!java.util.Arrays.asList("ADMIN","GIAO_VU","GIANG_VIEN").contains(role))
                throw new IllegalArgumentException("Vai trò hợp lệ: ADMIN, GIAO_VU hoặc GIANG_VIEN.");
            if((!update||!password.isEmpty())&&password.length()<6)throw new IllegalArgumentException("Mật khẩu cần ít nhất 6 ký tự.");
            if(role.equals("GIANG_VIEN")&&teacher.isEmpty())
                throw new IllegalArgumentException("Tài khoản giảng viên cần có mã giảng viên.");
            if(!role.equals("GIANG_VIEN"))teacher="";
            String sql;
            if(update){
                sql=password.isEmpty()?"UPDATE tai_khoan SET ten_dn=?,vai_tro=?,ma_gv=NULLIF(?,'' ) "
                        + "WHERE ma_tk=?":"UPDATE tai_khoan SET ten_dn=?,vai_tro=?,ma_gv=NULLIF(?,''),mat_khau=SHA2(?,256) WHERE ma_tk=?";}
            else sql="INSERT INTO tai_khoan(ten_dn,mat_khau,vai_tro,ma_gv) VALUES(?,SHA2(?,256),?,NULLIF(?,''))";
            try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            if(update){p.setString(1,username);p.setString(2,role);
                p.setString(3,teacher);int n=4;if(!password.isEmpty())p.setString(n++,password);
                p.setInt(n,Integer.parseInt(required(txtMaTK,"Mã tài khoản")));}
                else{p.setString(1,username);p.setString(2,password);p.setString(3,role);p.setString(4,teacher);
                }p.executeUpdate();
            }loadTK();
            clearTK();
        }catch(Exception e){showError(e);}
    }
    private void XoaTK(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaTaiKhoan(), "xóa tài khoản")) return;
        String id=txtMaTK.getText().trim();
        if(id.isEmpty()){warn("Chọn tài khoản cần xóa.");return;}
        if(txtTenDN.getText().trim().equals(MainMenu.tenDangNhap)){
            warn("Không thể xóa tài khoản đang đăng nhập.");return;}
        if(JOptionPane.showConfirmDialog(this,"Xóa tài khoản này?","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)
            return;
        try(Connection c=KNCSDL.getConnection();
                PreparedStatement p=c.prepareStatement("DELETE FROM tai_khoan WHERE ma_tk=?")){
            p.setInt(1,Integer.parseInt(id));
            p.executeUpdate();loadTK();
            clearTK();}catch(Exception e){showError(e);}}
    private void selectTK(){
        int r=tblTaiKhoan.getSelectedRow();
        if(r<0)return;
        r=tblTaiKhoan.convertRowIndexToModel(r);
        txtMaTK.setText(String.valueOf(tblTaiKhoan.getValueAt(r, 0)));
        txtTenDN.setText(String.valueOf(tblTaiKhoan.getValueAt(r, 1)));
        txtMatKhau.setText("");
        cboVaiTro.setSelectedItem(String.valueOf(tblTaiKhoan.getValueAt(r, 2)));
        txtMaGV.setText(String.valueOf(tblTaiKhoan.getValueAt(r, 3)));}
    private void clearTK(){
        txtTenDN.setText("");
        txtMatKhau.setText("");
        cboVaiTro.setSelectedIndex(0);
        txtMaTK.setText("");
        txtMaGV.setText("");
        tblTaiKhoan.clearSelection();
    }
    private void TimTK(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaTaiKhoan(), "xem danh sách tài khoản")) return;
        String keyword=txtTimKiem.getText().trim();
        String[] columns={"CAST(ma_tk AS CHAR)","ten_dn","vai_tro","COALESCE(ma_gv,'')"};
        int index=Math.max(0,Math.min(cboTieuChiTim.getSelectedIndex(),columns.length-1));
        DefaultTableModel model=(DefaultTableModel)tblTaiKhoan.getModel();model.setRowCount(0);
        try(Connection c=KNCSDL.getConnection();PreparedStatement p=c.prepareStatement("SELECT ma_tk,ten_dn,vai_tro,ma_gv,kich_hoat FROM tai_khoan WHERE "+columns[index]+" LIKE ? ORDER BY ma_tk")){
            p.setString(1,"%"+keyword+"%");
            try(ResultSet r=p.executeQuery()){while(r.next())model.addRow(new Object[]{r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getBoolean(5)?"Có":"Không"});}
        }catch(Exception e){showError(e);}
    }
    private void xuatTK(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaTaiKhoan(), "xuất danh sách tài khoản")) return;
        try{java.io.File f=CsvTransfer.chooseSave(this,"DanhSachTaiKhoan.csv");if(f!=null)CsvTransfer.exportTable(tblTaiKhoan,f);}
        catch(Exception e){CsvTransfer.showError(this,e);}
    }
    private void nhapTK(){
        if (!QuyenTruyCap.choPhep(this, QuyenTruyCap.duocSuaTaiKhoan(), "nhập tài khoản")) return;
        java.io.File f=CsvTransfer.chooseOpen(this,"Chọn CSV tài khoản: tên đăng nhập, mật khẩu, vai trò, mã GV");if(f==null)return;
        try{java.util.List<String[]> rows=CsvTransfer.read(f);int start=!rows.isEmpty()&&rows.get(0)[0].equalsIgnoreCase("Tên đăng nhập")?1:0;int count=0;
            try(Connection c=KNCSDL.getConnection()){c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("INSERT INTO tai_khoan(ten_dn,mat_khau,vai_tro,ma_gv) VALUES(?,SHA2(?,256),?,NULLIF(?,''))")){
                for(int i=start;i<rows.size();i++){String[] r=rows.get(i);if(r.length<4)throw new IllegalArgumentException("Dòng "+(i+1)+" cần đủ 4 cột: tên đăng nhập, mật khẩu, vai trò, mã giảng viên.");String role=r[2].trim().toUpperCase(java.util.Locale.ROOT);if(!java.util.Arrays.asList("ADMIN","GIAO_VU","GIANG_VIEN").contains(role))throw new IllegalArgumentException("Vai trò không hợp lệ tại dòng "+(i+1)+".");if(r[1].trim().length()<6)throw new IllegalArgumentException("Mật khẩu dòng "+(i+1)+" cần ít nhất 6 ký tự.");if("GIANG_VIEN".equals(role)&&r[3].trim().isEmpty())throw new IllegalArgumentException("Tài khoản giảng viên cần mã giảng viên tại dòng "+(i+1)+".");p.setString(1,r[0].trim());p.setString(2,r[1].trim());p.setString(3,role);p.setString(4,r[3].trim());p.addBatch();count++;}p.executeBatch();c.commit();
            }catch(Exception e){c.rollback();throw e;}}
            loadTK();JOptionPane.showMessageDialog(this,"Đã nhập "+count+" tài khoản.");
        }catch(Exception e){CsvTransfer.showError(this,e);}
    }
    
    private String required(javax.swing.JTextField field, String label) {
        String value=field.getText().trim();
        if(value.isEmpty())throw new IllegalArgumentException("Vui lòng nhập "+label+"!");
        return value;
    }
    private String required(javax.swing.JComboBox<?> cbo, String label) {
    Object selected = cbo.getSelectedItem();
    if (selected == null || selected.toString().trim().isEmpty()) {
        throw new IllegalArgumentException("Vui lòng chọn " + label + "!");
    }
    return selected.toString().trim();
}
    private void showError(Exception e){
        JOptionPane.showMessageDialog(this,e.getMessage(),"Không thể thực hiện thao tác",JOptionPane.ERROR_MESSAGE);}
    private void warn(String s){JOptionPane.showMessageDialog(this,s,"Thông báo",JOptionPane.WARNING_MESSAGE);}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        txtMaTK = new javax.swing.JTextField();
        txtMaGV = new javax.swing.JTextField();
        txtMatKhau = new javax.swing.JPasswordField();
        jLabel2 = new javax.swing.JLabel();
        txtTenDN = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cboVaiTro = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboTieuChiTim = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTaiKhoan = new javax.swing.JTable();
        roundPanel1 = new project_qldiem.RoundPanel();
        btnNhapExcel = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXuatExcel = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setBackground(new java.awt.Color(241, 245, 249));

        jPanel2.setBackground(new java.awt.Color(241, 245, 249));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin chi tiết"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(txtMaTK, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 210, 30));
        jPanel2.add(txtMaGV, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 210, 30));
        jPanel2.add(txtMatKhau, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 155, 210, 30));

        jLabel2.setText("Mã tài khoản");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));
        jPanel2.add(txtTenDN, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 40, 220, 30));

        jLabel3.setText("Tên đăng nhập");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, -1, -1));

        jLabel4.setText("Vai trò");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 90, -1, -1));

        jLabel6.setText("Mã GV");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, 10));

        javax.swing.JLabel jLabelMatKhau = new javax.swing.JLabel();
        jLabelMatKhau.setText("Mật khẩu (để trống nếu không đổi)");
        jPanel2.add(jLabelMatKhau, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 135, -1, -1));

        cboVaiTro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Giảng Viên", "Admin" }));
        jPanel2.add(cboVaiTro, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 220, 30));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("QUẢN LÝ TÀI KHOẢN");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(153, 153, 153));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        cboTieuChiTim.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã TK", "Tên đăng nhập", "Vai trò", "Mã GV" }));

        btnTimKiem.setBackground(new java.awt.Color(51, 153, 255));
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-search-20.png"))); // NOI18N
        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        tblTaiKhoan.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        tblTaiKhoan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblTaiKhoan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã TK", "Tên đăng nhập", "Vai trò", "Mã GV"
            }
        ));
        tblTaiKhoan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTaiKhoanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTaiKhoan);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 958, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 373, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        roundPanel1.setBackground(new java.awt.Color(241, 245, 249));
        roundPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNhapExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnNhapExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnNhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-20.png"))); // NOI18N
        btnNhapExcel.setText("Nhập Excel");
        btnNhapExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhapExcelActionPerformed(evt);
            }
        });
        roundPanel1.add(btnNhapExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 120, 30));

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
        btnCapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhatActionPerformed(evt);
            }
        });
        roundPanel1.add(btnCapNhat, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 110, 30));

        btnXuatExcel.setBackground(new java.awt.Color(51, 153, 255));
        btnXuatExcel.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-microsoft-excel-1-20.png"))); // NOI18N
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setPreferredSize(new java.awt.Dimension(88, 23));
        btnXuatExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelActionPerformed(evt);
            }
        });
        roundPanel1.add(btnXuatExcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 120, 30));

        btnXoa.setBackground(new java.awt.Color(51, 153, 255));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-remove-20.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(88, 23));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        roundPanel1.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 110, 30));

        btnLamMoi.setBackground(new java.awt.Color(51, 153, 255));
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project_qldiem/icon/icons8-refresh-20.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        roundPanel1.add(btnLamMoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 90, 120, 30));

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
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboTieuChiTim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnTimKiem))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 492, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 224, Short.MAX_VALUE)))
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
                    .addComponent(btnTimKiem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        TimTK();
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void tblTaiKhoanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTaiKhoanMouseClicked
        // TODO add your handling code here:
        selectTK();
    }//GEN-LAST:event_tblTaiKhoanMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        ThemTK();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnNhapExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNhapExcelActionPerformed
        // TODO add your handling code here:
        nhapTK();
    }//GEN-LAST:event_btnNhapExcelActionPerformed

    private void btnXuatExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelActionPerformed
        // TODO add your handling code here:
        xuatTK();
    }//GEN-LAST:event_btnXuatExcelActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        clearTK();
        txtTimKiem.setText("");
        loadTK();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        XoaTK();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnCapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapNhatActionPerformed
        // TODO add your handling code here:
        CapNhatTK();
    }//GEN-LAST:event_btnCapNhatActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        // TODO add your handling code here:
        TimTK();
    }//GEN-LAST:event_btnTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnNhapExcel;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.JComboBox<String> cboTieuChiTim;
    private javax.swing.JComboBox<String> cboVaiTro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private project_qldiem.RoundPanel roundPanel1;
    private javax.swing.JTable tblTaiKhoan;
    private javax.swing.JTextField txtMaGV;
    private javax.swing.JTextField txtMaTK;
    private javax.swing.JPasswordField txtMatKhau;
    private javax.swing.JTextField txtTenDN;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
