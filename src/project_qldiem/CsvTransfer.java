package project_qldiem;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

/** CSV helpers for files that Excel can open without extra project libraries. */
final class CsvTransfer {
    private CsvTransfer() { }

    static File chooseOpen(java.awt.Component parent, String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        return chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;
    }

    static File chooseSave(java.awt.Component parent, String name) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Lưu dữ liệu CSV (mở được bằng Excel)");
        chooser.setSelectedFile(new File(name));
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return null;
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        return file;
    }

    static void exportTable(JTable table, File file) throws java.io.IOException {
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(
                new java.io.FileOutputStream(file), StandardCharsets.UTF_8))) {
            out.write('\ufeff');
            TableModel model = table.getModel();
            List<String> header = new ArrayList<>();
            for (int c = 0; c < model.getColumnCount(); c++) header.add(model.getColumnName(c));
            writeRow(out, header);
            for (int r = 0; r < model.getRowCount(); r++) {
                List<String> row = new ArrayList<>();
                for (int c = 0; c < model.getColumnCount(); c++) {
                    Object value = model.getValueAt(r, c);
                    row.add(value == null ? "" : value.toString());
                }
                writeRow(out, row);
            }
        }
    }

    static List<String[]> read(File file) throws java.io.IOException {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(
                new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            boolean first = true;
            while ((line = in.readLine()) != null) {
                if (first && line.startsWith("\ufeff")) line = line.substring(1);
                first = false;
                if (!line.trim().isEmpty()) rows.add(parseRow(line));
            }
        }
        return rows;
    }

    private static String[] parseRow(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"'); i++;
                } else quoted = !quoted;
            } else if (ch == ',' && !quoted) {
                fields.add(field.toString()); field.setLength(0);
            } else field.append(ch);
        }
        fields.add(field.toString());
        return fields.toArray(new String[0]);
    }

    private static void writeRow(PrintWriter out, List<String> fields) {
        for (int i = 0; i < fields.size(); i++) {
            if (i > 0) out.print(',');
            String value = fields.get(i);
            out.print('"'); out.print(value.replace("\"", "\"\"")); out.print('"');
        }
        out.println();
    }

    static void showError(java.awt.Component parent, Exception ex) {
        JOptionPane.showMessageDialog(parent, ex.getMessage(), "Không thể thực hiện thao tác",
                JOptionPane.ERROR_MESSAGE);
    }
}
