package projects;
import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class CollegeManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/banking_system";
    private static final String username = "root";
    private static final String password = "password";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println();
                System.out.println("COLLEGE MANAGEMENT SYSTEM");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student Details");
                System.out.println("4. Delete Student");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        addStudent(connection, scanner);
                        break;
                    case 2:
                        viewStudents(connection);
                        break;
                    case 3:
                        updateStudent(connection, scanner);
                        break;
                    case 4:
                        deleteStudent(connection, scanner);
                        break;
                    case 0:
                        System.out.println("Exiting System...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void addStudent(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter student name: ");
            scanner.nextLine(); 
            String studentName = scanner.nextLine();
            System.out.print("Enter roll number: ");
            int rollNumber = scanner.nextInt();
            System.out.print("Enter department: ");
            scanner.nextLine(); 
            String department = scanner.nextLine();
            System.out.print("Enter contact number: ");
            String contactNumber = scanner.next();
            System.out.print("Enter course: ");
            String course = scanner.next();

            String sql = "INSERT INTO students (name, roll_number, department, contact_number, course) " +
                         "VALUES ('" + studentName + "', " + rollNumber + ", '" + department + "', '" + contactNumber + "', '" + course  + "')";
            
            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);
                System.out.println(affectedRows > 0 ? "Student added successfully!" : "Failed to add student.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void viewStudents(Connection connection) throws SQLException {
        String sql = "SELECT * FROM students";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            System.out.println("Student Records:");
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("student_id") + ", Name: " + resultSet.getString("name") +
                        ", Roll Number: " + resultSet.getInt("roll_number") + ", Department: " + resultSet.getString("department") +
                        ", Contact: " + resultSet.getString("contact_number")+ ", Course: " + resultSet.getString("course"));
            }
        }
    }

    private static void updateStudent(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter student ID to update: ");
            int studentId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter new name: ");
            String newName = scanner.nextLine();
            System.out.print("Enter new roll number: ");
            int newRollNumber = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter new department: ");
            String newDepartment = scanner.nextLine();
            System.out.print("Enter new contact number: ");
            String newContact = scanner.next();

            String sql = "UPDATE students SET name = '" + newName + "', roll_number = " + newRollNumber + 
                         ", department = '" + newDepartment + "', contact_number = '" + newContact + "' WHERE student_id = " + studentId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);
                System.out.println(affectedRows > 0 ? "Student updated successfully!" : "Update failed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteStudent(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter student ID to delete: ");
            int studentId = scanner.nextInt();
            
            String sql = "DELETE FROM students WHERE student_id = " + studentId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);
                System.out.println(affectedRows > 0 ? "Student deleted successfully!" : "Delete failed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


//students table


//CREATE TABLE Students (
//	    student_id INT AUTO_INCREMENT PRIMARY KEY,
//	    name VARCHAR(100) NOT NULL,
//	    roll_number VARCHAR(20) UNIQUE NOT NULL,
//	    course VARCHAR(50) NOT NULL,
//	    contact_number VARCHAR(15),
//	    email VARCHAR(100),
//	    admission_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
//	);
//	alter table Students
//	add column department varchar(20);
//	alter table students
//	modify course varchar(50) ;
//	select * from students;

