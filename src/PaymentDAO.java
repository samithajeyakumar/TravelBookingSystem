import java.sql.*;

public class PaymentDAO {
    private Connection connection;
    
    public PaymentDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    // Create payment
    public boolean createPayment(int ticketId, double amount) {
        String sql = "INSERT INTO payments (ticket_id, amount, payment_status) VALUES (?, ?, 'PENDING')";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, ticketId);
            stmt.setDouble(2, amount);
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error creating payment: " + e.getMessage());
            return false;
        }
    }
    
    // Process payment
    public boolean processPayment(int paymentId) {
        String sql = "UPDATE payments SET payment_status = 'PAID', payment_date = CURRENT_TIMESTAMP WHERE payment_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, paymentId);
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error processing payment: " + e.getMessage());
            return false;
        }
    }
    
    // Get payment by ticket ID
    public PaymentInfo getPaymentByTicketId(int ticketId) {
        String sql = "SELECT * FROM payments WHERE ticket_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, ticketId);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                PaymentInfo payment = new PaymentInfo();
                payment.setPaymentId(rs.getInt("payment_id"));
                payment.setTicketId(rs.getInt("ticket_id"));
                payment.setAmount(rs.getDouble("amount"));
                payment.setPaymentStatus(rs.getString("payment_status"));
                payment.setPaymentDate(rs.getTimestamp("payment_date"));
                return payment;
            }
        } catch (SQLException e) {
            System.err.println("Error getting payment: " + e.getMessage());
        }
        return null;
    }
}