import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student ID to update: ");
        int id = input.nextInt();

        input.nextLine();

        System.out.print("Enter new student name: ");
        String name = input.nextLine();

        System.out.print("Enter new course: ");
        String course = input.nextLine();

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            try {

                String sql = "UPDATE students SET name = ?, course = ? WHERE id = ?";

                PreparedStatement statement =
                    connection.prepareStatement(sql);

                statement.setString(1, name);
                statement.setString(2, course);
                statement.setInt(3, id);

                int rows = statement.executeUpdate();

                if (rows > 0) {

                    System.out.println("Student updated successfully!");

                } else {

                    System.out.println("Student ID not found!");
                }

                statement.close();
                connection.close();

            } catch (SQLException e) {

                e.printStackTrace();
            }

        } else {

            System.out.println("Database connection failed!");
        }

        input.close();
    }
}