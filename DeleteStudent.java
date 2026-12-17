import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteStudent {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student ID to delete: ");
        int id = input.nextInt();

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            try {

                String sql = "DELETE FROM students WHERE id = ?";

                PreparedStatement statement =
                    connection.prepareStatement(sql);

                statement.setInt(1, id);

                int rows = statement.executeUpdate();

                if (rows > 0) {

                    System.out.println("Student deleted successfully!");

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