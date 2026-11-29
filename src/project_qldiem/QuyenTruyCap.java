package project_qldiem;

import javax.swing.JOptionPane;
import java.awt.Component;

/** Central role checks used by both screen controls and CRUD handlers. */
public final class QuyenTruyCap {
    private QuyenTruyCap() {}

    public static boolean laAdmin() {
        return "ADMIN".equalsIgnoreCase(MainMenu.vaiTro);
    }

    public static boolean laGiaoVu() {
        return "GIAO_VU".equalsIgnoreCase(MainMenu.vaiTro);
    }

    public static boolean duocSuaSinhVien() {
        return laAdmin() || laGiaoVu();
    }

    public static boolean duocSuaCauTruc() {
        return laAdmin();
    }

    public static boolean duocSuaTaiKhoan() {
        return laAdmin();
    }

    public static boolean duocSuaDiem() {
        return laAdmin() || laGiaoVu() || MainMenu.isGiangVien();
    }

    public static boolean choPhep(Component parent, boolean allowed, String action) {
        if (allowed) return true;
        JOptionPane.showMessageDialog(parent,
                "Vai trò hiện tại không được phép " + action + ".",
                "Không đủ quyền", JOptionPane.WARNING_MESSAGE);
        return false;
    }
}
