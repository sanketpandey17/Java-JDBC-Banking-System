import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    static final String URL = "jdbc:mysql://localhost:3306/bank";
    static final String USER = "root";
    static final String PASSWORD = "@Sanket7762";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Connection Failed");
            return null;
        }
    }
}