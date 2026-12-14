import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewStudents {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            try {

                String sql = "SELECT * FROM students";

                PreparedStatement statement =
                    connection.prepareStatement(sql);

                ResultSet result = statement.executeQuery();

                System.out.println("\n------ STUDENT RECORDS ------");

                while (result.next()) {

                    int id = result.getInt("id");

                    String name = result.getString("name");

                    String course = result.getString("course");

                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Course: " + course);

                    System.out.println("-------------------------");
                }

                result.close();
                statement.close();
                connection.close();

            } catch (SQLException e) {

                e.printStackTrace();
            }

        } else {

            System.out.println("Database connection failed!");
        }
    }
}
