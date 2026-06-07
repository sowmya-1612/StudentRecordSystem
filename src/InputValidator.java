public class InputValidator {

    // Check if a text field is not empty
    public static boolean isNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            showError(fieldName + " cannot be empty.");
            return false;
        }
        return true;
    }

    // Check marks are between 0 and 100
    public static boolean isValidMarks(String value) {
        try {
            double marks = Double.parseDouble(value.trim());
            if (marks < 0 || marks > 100) {
                showError("Marks must be between 0 and 100.");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            showError("Marks must be a number (e.g. 85.5).");
            return false;
        }
    }

    // Check phone is 10 digits
    public static boolean isValidPhone(String value) {
        if (!value.trim().matches("\\d{10}")) {
            showError("Phone must be exactly 10 digits.");
            return false;
        }
        return true;
    }

    // Check email contains @ and a dot
    public static boolean isValidEmail(String value) {
        if (!value.trim().matches("^[\\w.]+@[\\w.]+\\.[a-z]{2,}$")) {
            showError("Enter a valid email (e.g. name@email.com).");
            return false;
        }
        return true;
    }

    // Check roll number format e.g. CS101
    public static boolean isValidRollNumber(String value) {
        if (!value.trim().matches("^[A-Z]{2}\\d{3}$")) {
            showError("Roll number format: 2 letters + 3 digits (e.g. CS101).");
            return false;
        }
        return true;
    }

    // Helper — shows a popup error message
    private static void showError(String message) {
        javax.swing.JOptionPane.showMessageDialog(
                null, message, "Validation Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}