import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cab_booking";
    private static final String USER = "root";
    private static final String PASSWORD = "password"; // Change if you have a MySQL password

    private static Connection connection = null;
    private static boolean connectionFailed = false;

    // Get database connection
    public static Connection getConnection() {
        if (connectionFailed) {
            return null;
        }
        
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✓ Database Connected Successfully!");
                connectionFailed = false;
            }
        } catch (ClassNotFoundException e) {
            System.err.println("✗ MySQL Driver not found: " + e.getMessage());
            System.err.println("Make sure mysql-connector-j-9.6.0.jar is in the lib folder");
            connectionFailed = true;
        } catch (SQLException e) {
            System.err.println("✗ Database Connection Failed: " + e.getMessage());
            System.err.println("Make sure MySQL server is running on localhost:3306");
            connectionFailed = true;
        }
        return connection;
    }

    // Save booking to database
    public static boolean saveBooking(String name, String pickup, String drop, String driver, double fare) {
        String query = "INSERT INTO bookings (name, pickup, drop_location, driver, fare) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection(); 
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, name);
            pst.setString(2, pickup);
            pst.setString(3, drop);
            pst.setString(4, driver);
            pst.setDouble(5, fare);

            int result = pst.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            System.err.println("✗ Error saving booking: " + e.getMessage());
            return false;
        }
    }

    // Get all bookings for display
    public static ResultSet getAllBookings() {
        String query = "SELECT id, name, pickup, drop_location, driver, fare, booking_date FROM bookings ORDER BY booking_date DESC";

        try {
            Connection conn = getConnection();
            if (conn != null) {
                Statement stmt = conn.createStatement();
                return stmt.executeQuery(query);
            }
        } catch (SQLException e) {
            System.err.println("✗ Error fetching bookings: " + e.getMessage());
        }
        return null;
    }

    // Get booking count
    public static int getBookingCount() {
        String query = "SELECT COUNT(*) FROM bookings";

        try {
            Connection conn = getConnection();
            if (conn == null) {
                System.out.println("Database not connected - showing 0 bookings");
                return 0;
            }
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("✗ Error getting booking count: " + e.getMessage());
        }
        return 0;
    }

    // Close connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("✗ Error closing connection: " + e.getMessage());
        }
    }
}
