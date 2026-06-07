import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentPanel extends JPanel {

    private JTable            table;
    private DefaultTableModel model;
    private StudentDAO        dao;
    private String            role;

    public StudentPanel(String role) {
        this.role = role;
        this.dao  = new StudentDAO();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(16,16,16,16));

        String[] cols = {"ID","Name","Roll No","Email","Phone","Marks"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(26);
        table.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadData());
        btnBar.add(refreshBtn);

        // Export CSV button — visible to all roles
        JButton exportBtn = new JButton("Export CSV");
        exportBtn.addActionListener(e ->
                CSVExporter.export(table, (JFrame) SwingUtilities.getWindowAncestor(this))
        );
        btnBar.add(exportBtn);

        // Admin-only buttons
        if (role.equals("ADMIN")) {
            JButton addBtn = new JButton("Add Student");
            addBtn.addActionListener(e -> {
                new AddStudentDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(this), dao);
                loadData();
            });
            btnBar.add(addBtn);

            JButton delBtn = new JButton("Delete");
            delBtn.addActionListener(e -> deleteSelected());
            btnBar.add(delBtn);
        }

        add(btnBar, BorderLayout.SOUTH);
        loadData();
    }

    public void loadData() {
        model.setRowCount(0);
        ArrayList<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No students found in database.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        for (Student s : list) {
            model.addRow(new Object[]{
                    s.getId(), s.getName(), s.getRollNumber(),
                    s.getEmail(), s.getPhone(), s.getMarks()
            });
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int ok = JOptionPane.showConfirmDialog(this,
                "Delete student ID " + id + "?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok == JOptionPane.YES_OPTION) {
            boolean deleted = dao.deleteStudent(id);
            JOptionPane.showMessageDialog(this,
                    deleted ? "Deleted successfully." : "Delete failed.");
            loadData();
        }
    }
}