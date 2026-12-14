import java.sql.Connection;

public class DatabaseTest {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            System.out.println("Java is successfully connected to MySQL!");

            try {
                connection.close();
                System.out.println("Connection closed successfully!");

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            System.out.println("Connection unsuccessful!");
        }
    }
}