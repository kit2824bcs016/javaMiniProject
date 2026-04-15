import java.sql.*;
import java.util.Scanner;

public class HostelManagementSystem {

    static final String URL = "jdbc:mysql://localhost:3306/hostel_db";
    static final String USER = "root";
    static final String PASSWORD = "root"; // change if needed

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int choice;

            do {
                System.out.println("\n--- Hostel Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addStudent(con, sc);
                        break;

                    case 2:
                        viewStudents(con);
                        break;

                    case 3:
                        updateStudent(con, sc);
                        break;

                    case 4:
                        deleteStudent(con, sc);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Add Student
    public static void addStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Room No: ");
        int room = sc.nextInt();

        System.out.print("Enter Fee: ");
        double fee = sc.nextDouble();

        String query = "INSERT INTO students(name, room_no, fee) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, room);
        ps.setDouble(3, fee);

        ps.executeUpdate();
        System.out.println("Student added successfully!");
    }

    // View Students
    public static void viewStudents(Connection con) throws SQLException {
        String query = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- Student List ---");
        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | Room: " +
                    rs.getInt("room_no") + " | Fee: " +
                    rs.getDouble("fee"));
        }
    }

    // Update Student
    public static void updateStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();

        System.out.print("Enter New Room No: ");
        int room = sc.nextInt();

        System.out.print("Enter New Fee: ");
        double fee = sc.nextDouble();

        String query = "UPDATE students SET room_no=?, fee=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, room);
        ps.setDouble(2, fee);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Updated successfully!");
        else
            System.out.println("Student not found!");
    }

    // Delete Student
    public static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Deleted successfully!");
        else
            System.out.println("Student not found!");
    }
}