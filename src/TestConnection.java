import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/travel_booking_system";
            String username = "root";
            String password = "Samitha--29"; // Put your actual password
            
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("✓ Database connected successfully!");
            conn.close();
        } catch (Exception e) {
            System.out.println("✗ Connection failed: " + e.getMessage());
        }
    }
}