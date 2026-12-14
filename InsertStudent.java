import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertStudent {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter course: ");
        String course = input.nextLine();

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            try {

                String sql = "INSERT INTO students (name, course) VALUES (?, ?)";

                PreparedStatement statement = connection.prepareStatement(sql);

                statement.setString(1, name);
                statement.setString(2, course);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student inserted successfully!");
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