import java.sql.*;
import java.util.ArrayList;

public class AttendanceDAO {

    private Connection conn;

    public AttendanceDAO() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    // CREATE — mark attendance for a student
    public boolean markAttendance(int studentId, String date, String status) {
        String sql = "INSERT INTO attendance (student_id, date, status) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setString(2, date);
            ps.setString(3, status);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Mark failed: " + e.getMessage());
            return false;
        }
    }

    // READ — get all attendance for one student
    public ArrayList<String> getAttendanceByStudent(int studentId) {
        ArrayList<String> records = new ArrayList<>();
        String sql = "SELECT date, status FROM attendance WHERE student_id = ? ORDER BY date";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                records.add(rs.getString("date") + " → " + rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Fetch failed: " + e.getMessage());
        }
        return records;
    }

    // READ — count present days for a student
    public int getPresentCount(int studentId) {
        String sql = "SELECT COUNT(*) FROM attendance WHERE student_id=? AND status='PRESENT'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Count failed: " + e.getMessage());
        }
        return 0;
    }

    // UPDATE — change a status (e.g. ABSENT → LATE)
    public boolean updateStatus(int studentId, String date, String newStatus) {
        String sql = "UPDATE attendance SET status=? WHERE student_id=? AND date=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, studentId);
            ps.setString(3, date);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
            return false;
        }
    }
}