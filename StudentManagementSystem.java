import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        input.close();
    }

    // 1. REGISTER STUDENT
    public static void registerStudent() {

    System.out.println("\n--- REGISTER STUDENT ---");

    System.out.print("Enter student name: ");
    String name = input.nextLine();

    System.out.print("Enter registration number: ");
    String registrationNumber = input.nextLine();

    System.out.print("Enter course: ");
    String course = input.nextLine();

    System.out.print("Enter phone number: ");
    String phone = input.nextLine();

    System.out.print("Enter year of study: ");
    int yearOfStudy;

while (true) {

    System.out.print("Enter year of study (1, 2, 3, 4): ");

    try {
        yearOfStudy = Integer.parseInt(input.nextLine());

        if (yearOfStudy >= 1 && yearOfStudy <= 4) {
            break;
        }

        System.out.println("Please enter a year between 1 and 4.");

    } catch (NumberFormatException e) {

        System.out.println("Invalid input! Enter a number.");
    }
}

    System.out.print("Enter semester: ");
    String semester = input.nextLine();

    System.out.print("Enter email: ");
    String email = input.nextLine();

  String gender;

while (true) {

    System.out.print("Enter gender (Male/Female): ");

    gender = input.nextLine().trim();

    if (gender.equalsIgnoreCase("Male") ||
        gender.equalsIgnoreCase("Female") ||
        gender.equalsIgnoreCase("M") ||
        gender.equalsIgnoreCase("F")) {

        if (gender.equalsIgnoreCase("M")) {
            gender = "Male";
        } else if (gender.equalsIgnoreCase("F")) {
            gender = "Female";
        }

        break;

    } else {
        System.out.println("Invalid gender! Enter Male or Female.");
    }
}

    String sql = "INSERT INTO students "
            + "(name, registration_number, course, phone, "
            + "year_of_study, semester, email, gender) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection connection = DBConnection.getConnection()) {

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, registrationNumber);
            statement.setString(3, course);
            statement.setString(4, phone);
            statement.setInt(5, yearOfStudy);
            statement.setString(6, semester);
            statement.setString(7, email);
            statement.setString(8, gender);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent registered successfully!");
            }
        }

} catch (SQLException e) {

    if (e.getErrorCode() == 1062) {

        System.out.println("\nRegistration number already exists!");
        System.out.println("Please use a different registration number.");

    } else {

        System.out.println("Error registering student!");
        e.printStackTrace();
    }

} catch (NumberFormatException e) {

    System.out.println("Invalid year of study! Please enter a number.");
}
}

    // 2. VIEW ALL STUDENTS
public static void viewStudents() {

    System.out.println("\n--- ALL REGISTERED STUDENTS ---");

    String sql = "SELECT * FROM students";

    try (
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet result = statement.executeQuery()
    ) {

        boolean found = false;

        while (result.next()) {

            found = true;

            System.out.println("\n-----------------------------");

            System.out.println("ID: " + result.getInt("id"));

            System.out.println("Name: " + result.getString("name"));

            System.out.println("Registration Number: " + result.getString("registration_number"));

            System.out.println("Course: " + result.getString("course"));

            System.out.println("Phone: " + result.getString("phone"));

            System.out.println("Year of Study: " + result.getInt("year_of_study"));

            System.out.println("Semester: " + result.getString("semester"));

            System.out.println("Email: " + result.getString("email"));

            System.out.println("Gender: " + result.getString("gender"));
        }

        if (!found) {
            System.out.println("No student records found.");
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving students!");
        e.printStackTrace();
    }
}
    // 3. SEARCH STUDENT
    public static void searchStudent() {

        System.out.println("\n--- SEARCH STUDENT ---");

        System.out.print("Enter student ID: ");
        int id = readId();

        String sql = "SELECT * FROM students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("\nStudent Found!");

                    System.out.println("ID: " + result.getInt("id"));

                    System.out.println("Name: " + result.getString("name"));

                    System.out.println("Course: " + result.getString("course"));

                } else {

                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
            e.printStackTrace();
        }
    }

    // 4. UPDATE STUDENT
    public static void updateStudent() {

        System.out.println("\n--- UPDATE STUDENT ---");

        System.out.print("Enter student ID to update: ");
        int id = readId();

        System.out.print("Enter new student name: ");
        String name = input.nextLine();

        System.out.print("Enter new course: ");
        String course = input.nextLine();

        String sql = "UPDATE students SET name = ?, course = ? WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);
            statement.setString(2, course);
            statement.setInt(3, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating student!");
            e.printStackTrace();
        }
    }

    // 5. DELETE STUDENT
    public static void deleteStudent() {

        System.out.println("\n--- DELETE STUDENT ---");

        System.out.print("Enter student ID to delete: ");
        int id = readId();

        System.out.print("Are you sure you want to delete this student? (yes/no): ");

        String confirmation = input.nextLine();

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        String sql = "DELETE FROM students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student!");
            e.printStackTrace();
        }
    }

    // READ AND VALIDATE STUDENT ID
    public static int readId() {

        while (true) {

            try {

                int id = Integer.parseInt(input.nextLine());

                if (id > 0) {
                    return id;
                }

                System.out.print("ID must be greater than zero. Try again: ");

            } catch (NumberFormatException e) {

                System.out.print("Invalid ID. Enter a number: ");
            }
        }
    }
}