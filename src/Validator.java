public class Validator {

    // Check if a String is null or blank
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Marks must be a number between 0 and 100
    public static boolean isValidMarks(String marksText) {
        try {
            double m = Double.parseDouble(marksText.trim());
            return m >= 0 && m <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Phone must be exactly 10 digits
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches("\\d{10}");
    }

    // Basic email format check — must have @ and a dot after it
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.]+@[\\w]+\\.[a-zA-Z]{2,}$");
    }

    // Roll number must be letters+digits only (e.g. CS101)
    public static boolean isValidRollNumber(String roll) {
        return roll != null && roll.trim().matches("[A-Za-z0-9]+");
    }
}