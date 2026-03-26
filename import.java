import java.sql.*;
import java.util.Scanner;

public class CourseRegistrationSystem {
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "yourpassword";

    private Connection conn;

    public CourseRegistrationSystem() throws SQLException {
        conn = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Register a student for a course
    public void registerCourse(int studentId, int courseId) throws SQLException {
        // Check for duplicate registration
        String checkQuery = "SELECT * FROM registration WHERE student_id=? AND course_id=?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setInt(1, studentId);
        checkStmt.setInt(2, courseId);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            System.out.println("❌ Duplicate registration not allowed!");
            return;
        }

        String insertQuery = "INSERT INTO registration(student_id, course_id, reg_date) VALUES (?, ?, CURDATE())";
        PreparedStatement stmt = conn.prepareStatement(insertQuery);
        stmt.setInt(1, studentId);
        stmt.setInt(2, courseId);
        stmt.executeUpdate();

        System.out.println("✅ Registration successful!");
    }

    // Display all courses registered by a student
    public void displayRegistrations(int studentId) throws SQLException {
        String query = "SELECT r.reg_id, c.course_name, c.credits, r.reg_date " +
                       "FROM registration r JOIN course c ON r.course_id=c.course_id " +
                       "WHERE r.student_id=?";
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, studentId);
        ResultSet rs = stmt.executeQuery();

        System.out.println("\n📚 Registered Courses:");
        while (rs.next()) {
            System.out.println("RegID: " + rs.getInt("reg_id") +
                               " | Course: " + rs.getString("course_name") +
                               " | Credits: " + rs.getInt("credits") +
                               " | Date: " + rs.getDate("reg_date"));
        }
    }

    // Edit registration (change course)
    public void editRegistration(int regId, int newCourseId) throws SQLException {
        String updateQuery = "UPDATE registration SET course_id=? WHERE reg_id=?";
        PreparedStatement stmt = conn.prepareStatement(updateQuery);
        stmt.setInt(1, newCourseId);
        stmt.setInt(2, regId);
        int rows = stmt.executeUpdate();

        if (rows > 0) {
            System.out.println("✏️ Registration updated successfully!");
        } else {
            System.out.println("⚠️ Registration not found!");
        }
    }

    // Delete registration
    public void deleteRegistration(int regId) throws SQLException {
        String deleteQuery = "DELETE FROM registration WHERE reg_id=?";
        PreparedStatement stmt = conn.prepareStatement(deleteQuery);
        stmt.setInt(1, regId);
        int rows = stmt.executeUpdate();

        if (rows > 0) {
            System.out.println("🗑️ Registration deleted successfully!");
        } else {
            System.out.println("⚠️ Registration not found!");
        }
    }

    // Main menu
    public static void main(String[] args) {
        try {
            CourseRegistrationSystem crs = new CourseRegistrationSystem();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== Student Course Registration System =====");
                System.out.println("1. Register Course");
                System.out.println("2. Display Registrations");
                System.out.println("3. Edit Registration");
                System.out.println("4. Delete Registration");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();
                        System.out.print("Enter Course ID: ");
                        int cid = sc.nextInt();
                        crs.registerCourse(sid, cid);
                        break;
                    case 2:
                        System.out.print("Enter Student ID: ");
                        sid = sc.nextInt();
                        crs.displayRegistrations(sid);
                        break;
                    case 3:
                        System.out.print("Enter Registration ID: ");
                        int rid = sc.nextInt();
                        System.out.print("Enter New Course ID: ");
                        cid = sc.nextInt();
                        crs.editRegistration(rid, cid);
                        break;
                    case 4:
                        System.out.print("Enter Registration ID: ");
                        rid = sc.nextInt();
                        crs.deleteRegistration(rid);
                        break;
                    case 5:
                        System.out.println("👋 Exiting...");
                        sc.close();
                        return;
                    default:
                        System.out.println("⚠️ Invalid choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}