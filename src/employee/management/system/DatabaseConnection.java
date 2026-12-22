package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Ahmed
 */
public class DatabaseConnection {

    // Database connection information
    private static final String URL
            = "jdbc:mysql://localhost:3306/employee_management";

    private static final String USER = "root";

    private static final String PASSWORD
            = System.getenv("MYSQL_PASSWORD");

    // Establish a connection to the database
    public static Connection getConnection() throws SQLException {
        if (PASSWORD == null || PASSWORD.isEmpty()) {
            throw new SQLException("MYSQL_PASSWORD is not configured.");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
