import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {
    private Connection connection;
    
    public PassengerDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    // Create account
    public boolean createAccount(Passenger passenger) {
        String sql = "INSERT INTO passengers (name, age, gender, email, username, password) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, passenger.getName());
            stmt.setInt(2, passenger.getAge());
            stmt.setString(3, String.valueOf(passenger.getGender()));
            stmt.setString(4, passenger.getEmail());
            stmt.setString(5, passenger.getUsername());
            stmt.setString(6, passenger.getPassword());
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }
    
    // Authenticate user
    public Passenger authenticate(String username, String password) {
        String sql = "SELECT * FROM passengers WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Passenger(
                    rs.getInt("passenger_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender").charAt(0),
                    rs.getString("email"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            System.err.println("Authentication error: " + e.getMessage());
        }
        return null;
    }
    
    // Update password
    public boolean updatePassword(String username, String newPassword) {
        String sql = "UPDATE passengers SET password = ? WHERE username = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, newPassword);
            stmt.setString(2, username);
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error updating password: " + e.getMessage());
            return false;
        }
    }
    
    // Delete account
    public boolean deleteAccount(int passengerId) {
        String sql = "DELETE FROM passengers WHERE passenger_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, passengerId);
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting account: " + e.getMessage());
            return false;
        }
    }
}