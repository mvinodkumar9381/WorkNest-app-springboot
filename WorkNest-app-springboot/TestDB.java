import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/taskmanagement2?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "3456";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("SUCCESS: Database connection established!");
            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: Driver not found: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("ERROR: Connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
