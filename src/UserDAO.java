import java.sql.*;

public class UserDAO {

    private Connection conn;

    public UserDAO() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    // Returns the role ("ADMIN" or "STUDENT") if credentials match
    // Returns null if username/password is wrong
    public String login(String username, String password) {
        String sql = "SELECT role FROM users WHERE username=? AND password=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("role"); // "ADMIN" or "STUDENT"
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null; // no match found
    }

    // Returns student id linked to this username (for student view)
    public int getStudentIdByUsername(String username) {
        String sql = "SELECT s.id FROM students s " +
                "JOIN users u ON s.user_id = u.id " +
                "WHERE u.username = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return -1;
    }
}