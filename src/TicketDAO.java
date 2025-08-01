import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    private Connection connection;
    
    public TicketDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    // Book ticket
    public int bookTicket(int passengerId, int busScheduleId) {
        String sql = "INSERT INTO tickets (passenger_id, bus_schedule_id, seat_number) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, passengerId);
            stmt.setInt(2, busScheduleId);
            stmt.setInt(3, generateSeatNumber(busScheduleId)); // Generate seat number
            
            int result = stmt.executeUpdate();
            if (result > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    return keys.getInt(1); // Return ticket ID
                }
            }
        } catch (SQLException e) {
            System.err.println("Error booking ticket: " + e.getMessage());
        }
        return -1;
    }
    
    // Cancel ticket
    public boolean cancelTicket(int ticketId) {
        String sql = "UPDATE tickets SET status = 'CANCELLED' WHERE ticket_id = ? AND status = 'BOOKED'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, ticketId);
            
            int result = stmt.executeUpdate();
            if (result > 0) {
                // Also increase seat availability
                increaseSeatAvailability(ticketId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error cancelling ticket: " + e.getMessage());
        }
        return false;
    }
    
    // Get tickets by passenger
    public List<TicketInfo> getTicketsByPassenger(int passengerId) {
        List<TicketInfo> tickets = new ArrayList<>();
        String sql = "SELECT t.ticket_id, t.seat_number, t.booking_date, t.status, " +
             "br.start_location, br.end_location, br.duration, br.travel_date, " +
             "bs.timing, bs.cost, bd.register_no " +
             "FROM tickets t " +
             "JOIN bus_schedules bs ON t.bus_schedule_id = bs.bus_schedule_id " +
             "JOIN bus_routes br ON bs.bus_schedule_id = br.bus_schedule_id " +
             "JOIN bus_details bd ON bs.bus_id = bd.bus_id " +
             "WHERE t.passenger_id = ? " +
             "ORDER BY t.booking_date DESC";

        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, passengerId);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                TicketInfo ticket = new TicketInfo();
                ticket.setTicketId(rs.getInt("ticket_id"));
                ticket.setSeatNumber(rs.getInt("seat_number"));
                ticket.setBookingDate(rs.getTimestamp("booking_date"));
                ticket.setStatus(rs.getString("status"));
                ticket.setStartLocation(rs.getString("start_location"));
                ticket.setEndLocation(rs.getString("end_location"));
                ticket.setDuration(rs.getString("duration"));
                ticket.setTravelDate(rs.getDate("travel_date"));
                ticket.setTiming(rs.getString("timing"));
                ticket.setCost(rs.getDouble("cost"));
                ticket.setRegisterNo(rs.getString("register_no"));
                
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            System.err.println("Error getting tickets: " + e.getMessage());
        }
        return tickets;
    }
    
    // Generate seat number (simple implementation)
    private int generateSeatNumber(int busScheduleId) {
        String sql = "SELECT COUNT(*) + 1 as next_seat FROM tickets WHERE bus_schedule_id = ? AND status = 'BOOKED'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, busScheduleId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("next_seat");
            }
        } catch (SQLException e) {
            System.err.println("Error generating seat number: " + e.getMessage());
        }
        return 1;
    }
    
    // Increase seat availability when ticket is cancelled
    private void increaseSeatAvailability(int ticketId) {
        String sql = "UPDATE bus_schedules " +
             "SET seat_available = seat_available + 1 " +
             "WHERE bus_schedule_id = (" +
             "    SELECT bus_schedule_id FROM tickets WHERE ticket_id = ?" +
             ")";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, ticketId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error increasing seat availability: " + e.getMessage());
        }
    }
}