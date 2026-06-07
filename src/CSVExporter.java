import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;

public class CSVExporter {

    // Exports a JTable to a CSV file chosen by the user
    public static void export(JTable table, JFrame parent) {

        // Open a Save dialog so user picks where to save
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save students as CSV");
        chooser.setSelectedFile(new File("students.csv"));

        int result = chooser.showSaveDialog(parent);
        if (result != JFileChooser.APPROVE_OPTION) return; // user cancelled

        File file = chooser.getSelectedFile();
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {

            // Write column headers
            for (int c = 0; c < model.getColumnCount(); c++) {
                pw.print(model.getColumnName(c));
                if (c < model.getColumnCount() - 1) pw.print(",");
            }
            pw.println();

            // Write each row of data
            for (int r = 0; r < model.getRowCount(); r++) {
                for (int c = 0; c < model.getColumnCount(); c++) {
                    pw.print(model.getValueAt(r, c));
                    if (c < model.getColumnCount() - 1) pw.print(",");
                }
                pw.println();
            }

            JOptionPane.showMessageDialog(parent,
                    "Exported successfully to:\n" + file.getAbsolutePath());

        } catch (IOException e) {
            JOptionPane.showMessageDialog(parent, "Export failed: " + e.getMessage());
        }
    }
}