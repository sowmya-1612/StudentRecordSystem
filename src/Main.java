import javax.swing.SwingUtilities;
public class Main {

    public static void main(String[] args) {

        // SwingUtilities.invokeLater ensures UI runs on the correct thread
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}