import java.sql.*;
import java.util.ArrayList;

public class CourseDAO {

    private Connection conn;

    public CourseDAO() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    // CREATE
    public boolean addCourse(String name, String code, int credits) {
        String sql = "INSERT INTO courses (course_name, course_code, credits) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, code);
            ps.setInt(3, credits);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add failed: " + e.getMessage());
            return false;
        }
    }

    // READ ALL
    public ArrayList<String> getAllCourses() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("course_code") + " | " +
                        rs.getString("course_name") + " | Credits: " +
                        rs.getInt("credits"));
            }
        } catch (SQLException e) {
            System.out.println("Fetch failed: " + e.getMessage());
        }
        return list;
    }

    // READ — grades report for a student across all courses (JOIN)
    public void printStudentReport(int studentId) {
        String sql = "SELECT s.name, c.course_name, g.marks, g.grade " +
                "FROM grades g " +
                "JOIN students s ON g.student_id = s.id " +
                "JOIN courses  c ON g.course_id  = c.id " +
                "WHERE g.student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- Report for Student ID: " + studentId + " ---");
            while (rs.next()) {
                System.out.printf("%-15s %-20s Marks: %.1f  Grade: %s%n",
                        rs.getString("name"),
                        rs.getString("course_name"),
                        rs.getDouble("marks"),
                        rs.getString("grade"));
            }
        } catch (SQLException e) {
            System.out.println("Report failed: " + e.getMessage());
        }
    }

    // DELETE
    public boolean deleteCourse(int id) {
        String sql = "DELETE FROM courses WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
            return false;
        }
    }
}