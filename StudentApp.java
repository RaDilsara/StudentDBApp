import java.sql.*;
import java.util.Scanner;

public class StudentApp {
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb1";
    private static final String USER = "studentapp";   // change if needed
    private static final String PASSWORD = "app123"; // change to your MySQL password

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void insertStudent(Scanner sc) {
        try (Connection conn = connect()) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter grade: ");
            String grade = sc.nextLine();

            String sql = "INSERT INTO students(name, age, grade) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, grade);
            pst.executeUpdate();
            System.out.println("✅ Student added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void viewStudents() {
        try (Connection conn = connect()) {
            String sql = "SELECT * FROM students";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n--- Student List ---");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %s\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("grade"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateStudent(Scanner sc) {
        try (Connection conn = connect()) {
            System.out.print("Enter student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            System.out.print("Enter new age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter new grade: ");
            String grade = sc.nextLine();

            String sql = "UPDATE students SET name=?, age=?, grade=? WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, grade);
            pst.setInt(4, id);
            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student updated successfully.");
            } else {
                System.out.println("⚠️ No student found with that ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteStudent(Scanner sc) {
        try (Connection conn = connect()) {
            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student deleted successfully.");
            } else {
                System.out.println("⚠️ No student found with that ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found. Install mysql-connector-java.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Database Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: insertStudent(sc); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(sc); break;
                case 4: deleteStudent(sc); break;
                case 5: System.out.println("👋 Exiting..."); break;
                default: System.out.println("Invalid choice, try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
