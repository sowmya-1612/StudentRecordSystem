import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard(String role, String username, int studentId) {
        setTitle("Dashboard — " + username + " (" + role + ")");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Sidebar ---
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(45, 62, 80));
        sidebar.setPreferredSize(new Dimension(180, 600));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        JLabel appName = new JLabel("SRS");
        appName.setForeground(Color.WHITE);
        appName.setFont(new Font("Arial", Font.BOLD, 22));
        appName.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(appName);
        sidebar.add(Box.createVerticalStrut(8));

        // Show username and role badge in sidebar
        JLabel userLabel = new JLabel(username, SwingConstants.CENTER);
        userLabel.setForeground(new Color(180,200,220));
        userLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(userLabel);
        sidebar.add(Box.createVerticalStrut(20));

        // Content area using CardLayout
        JPanel contentArea = new JPanel(new CardLayout());

        // StudentPanel receives role — hides Add/Delete for STUDENT role
        StudentPanel studentPanel = new StudentPanel(role);
        contentArea.add(studentPanel, "STUDENTS");
        contentArea.add(new JLabel("  Attendance panel — Phase 7"), "ATTENDANCE");
        contentArea.add(new JLabel("  Grades panel — Phase 7"),     "GRADES");

        addNavButton(sidebar, contentArea, "Students",   "STUDENTS");
        addNavButton(sidebar, contentArea, "Attendance", "ATTENDANCE");
        addNavButton(sidebar, contentArea, "Grades",     "GRADES");

        // Logout button at the bottom of sidebar
        sidebar.add(Box.createVerticalGlue());
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setMaximumSize(new Dimension(160, 36));
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        sidebar.add(logoutBtn);

        add(sidebar,     BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    private void addNavButton(JPanel sidebar, JPanel content, String label, String card) {
        JButton btn = new JButton(label);
        btn.setMaximumSize(new Dimension(160, 36));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(52, 73, 94));
        btn.setFocusPainted(false);
        btn.addActionListener(e -> {
            CardLayout cl = (CardLayout) content.getLayout();
            cl.show(content, card);
        });
        sidebar.add(btn);
        sidebar.add(Box.createVerticalStrut(8));
    }
}