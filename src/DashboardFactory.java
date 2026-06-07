public class DashboardFactory {

    // Factory Pattern — caller doesn't need to know WHICH dashboard to create
    // Just pass the role and get back the right MainDashboard
    public static MainDashboard createDashboard(String role, String username) {
        switch (role) {
            case "ADMIN":
                return new MainDashboard("ADMIN", username, -1);
            case "STUDENT":
                UserDAO userDAO = new UserDAO();
                int studentId = userDAO.getStudentIdByUsername(username);
                return new MainDashboard("STUDENT", username, studentId);
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}