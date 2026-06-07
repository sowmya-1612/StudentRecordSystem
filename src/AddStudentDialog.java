import javax.swing.*;
import java.awt.*;

public class AddStudentDialog extends JDialog {

    public AddStudentDialog(JFrame parent, StudentDAO dao) {
        super(parent, "Add New Student", true); // true = modal
        setSize(360, 280);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,10,6,10);
        g.fill   = GridBagConstraints.HORIZONTAL;

        JTextField nameF  = addRow(g, "Name:",        0);
        JTextField rollF  = addRow(g, "Roll Number:", 1);
        JTextField emailF = addRow(g, "Email:",       2);
        JTextField phoneF = addRow(g, "Phone:",       3);
        JTextField marksF = addRow(g, "Marks:",       4);

        // Save button
        g.gridx=0; g.gridy=5; g.gridwidth=2;
        JButton saveBtn = new JButton("Save");
        add(saveBtn, g);

        saveBtn.addActionListener(e -> {
            // Validate — name and roll number must not be empty
            if (nameF.getText().trim().isEmpty() || rollF.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and Roll Number are required.");
                return;
            }
            double marks = 0;
            try {
                marks = Double.parseDouble(marksF.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Marks must be a number.");
                return;
            }
            Student s = new Student(0,
                    nameF.getText().trim(),
                    rollF.getText().trim(),
                    emailF.getText().trim(),
                    marks,
                    phoneF.getText().trim()
            );
            boolean ok = dao.addStudent(s);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Student added successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed. Roll number may already exist.");
            }
        });
        setVisible(true);
    }

    private JTextField addRow(GridBagConstraints g, String labelText, int row) {
        g.gridx=0; g.gridy=row; g.gridwidth=1;
        add(new JLabel(labelText), g);
        g.gridx=1;
        JTextField field = new JTextField(15);
        add(field, g);
        return field;
    }
}