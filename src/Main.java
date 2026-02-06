import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        // Initialize GUI frames
        new LoginFrame();         // Show login first
        // new CancelTicketFrame(); // Optional: show after login or from dashboard

        // Test MySQL connection
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();

            if (connection != null) {
                System.out.println("Connection established successfully!");
            } else {
                System.err.println("Failed to connect to MySQL.");
            }

        } catch (Exception e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Connection closed.");
                } catch (Exception e) {
                    System.err.println("Error closing the connection: " + e.getMessage());
                }
            }
        }
    }
}