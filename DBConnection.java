import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        String url = "jdbc:mariadb://localhost:3306/java_db?allowPublicKeyRetrieval=true";
        String username = "javauser";
        String password = "JavaPass123!";

        try {

            Class.forName("org.mariadb.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                url,
                username,
                password
            );

            System.out.println("Database connected successfully!");

            return connection;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database connection failed!");

            e.printStackTrace();

            return null;
        }
    }
}