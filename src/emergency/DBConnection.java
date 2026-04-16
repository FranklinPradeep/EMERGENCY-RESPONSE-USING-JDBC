package emergency;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection - provides a single shared JDBC connection.
 * Update DB_URL, USER, and PASSWORD to match your MySQL setup.
 */
public class DBConnection {

    private static final String DB_URL  = "jdbc:mysql://localhost:3307/emergency_response_db";
    private static final String USER     = "root";        // <-- change if needed
    private static final String PASSWORD = "";            // <-- change if needed

    private static Connection connection = null;

    /** Returns (or creates) the shared connection. */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            System.out.println("[DB] Connected to emergency_response_db.");
        }
        return connection;
    }

    /** Closes the shared connection. */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DB] Error closing connection: " + e.getMessage());
        }
    }
}
