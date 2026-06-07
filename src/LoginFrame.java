import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField    usernameField;
    private JPasswordField passwordField;
    private JLabel         errorLabel;
    private UserDAO        userDAO = new UserDAO(); // DB login

    public LoginFrame() {
        setTitle("Student Record System — Login");
        setSize(380, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,10,6,10);
        g.fill   = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Student Record System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        g.gridx=0; g.gridy=0; g.gridwidth=2;
        add(title, g);

        g.gridwidth=1; g.gridx=0; g.gridy=1;
        add(new JLabel("Username:"), g);
        g.gridx=1;
        usernameField = new JTextField(15);
        add(usernameField, g);

        g.gridx=0; g.gridy=2;
        add(new JLabel("Password:"), g);
        g.gridx=1;
        passwordField = new JPasswordField(15);
        add(passwordField, g);

        g.gridx=0; g.gridy=3; g.gridwidth=2;
        JButton loginBtn = new JButton("Login");
        add(loginBtn, g);

        g.gridy=4;
        errorLabel = new JLabel("", SwingConstants.CENTER);
        errorLabel.setForeground(Color.RED);
        add(errorLabel, g);

        loginBtn.addActionListener(e -> handleLogin());
        passwordField.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            errorLabel.setText("Please enter username and password.");
            return;
        }

        // Ask the DATABASE — not hardcoded strings
        String role = userDAO.login(user, pass);

        if (role != null) {
            // Factory creates the right dashboard for this role
            MainDashboard dashboard = DashboardFactory.createDashboard(role, user);
            dashboard.setVisible(true);
            dispose();
        } else {
            errorLabel.setText("Invalid username or password.");
        }
    }
}