import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusRouteDAO {
    private Connection connection;
    
    public BusRouteDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    // Search routes by departure and destination
    public List<BusRouteInfo> searchRoutes(String departure, String destination) {
        List<BusRouteInfo> routes = new ArrayList<>();
        String sql = "SELECT br.route_id, br.start_location, br.end_location, br.duration, " +
             "br.travel_date, bs.bus_schedule_id, bs.timing, bs.seat_available, " +
             "bs.cost, bd.bus_id, bd.register_no, bd.seating_type, bd.total_seats " +
             "FROM bus_routes br " +
             "JOIN bus_schedules bs ON br.bus_schedule_id = bs.bus_schedule_id " +
             "JOIN bus_details bd ON bs.bus_id = bd.bus_id " +
             "WHERE br.start_location = ? AND br.end_location = ? " +
             "AND bs.seat_available > 0 " +
             "ORDER BY bs.cost ASC";

        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, departure);
            stmt.setString(2, destination);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                BusRouteInfo route = new BusRouteInfo();
                route.setRouteId(rs.getInt("route_id"));
                route.setStartLocation(rs.getString("start_location"));
                route.setEndLocation(rs.getString("end_location"));
                route.setDuration(rs.getString("duration"));
                route.setTravelDate(rs.getDate("travel_date"));
                route.setBusScheduleId(rs.getInt("bus_schedule_id"));
                route.setTiming(rs.getString("timing"));
                route.setSeatAvailable(rs.getInt("seat_available"));
                route.setCost(rs.getDouble("cost"));
                route.setBusId(rs.getInt("bus_id"));
                route.setRegisterNo(rs.getString("register_no"));
                route.setSeatingType(rs.getString("seating_type"));
                route.setTotalSeats(rs.getInt("total_seats"));
                
                routes.add(route);
            }
        } catch (SQLException e) {
            System.err.println("Error searching routes: " + e.getMessage());
        }
        return routes;
    }
    
    // Update seat availability
    public boolean updateSeatAvailability(int busScheduleId, int seatsToReduce) {
        String sql = "UPDATE bus_schedules SET seat_available = seat_available - ? WHERE bus_schedule_id = ? AND seat_available >= ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, seatsToReduce);
            stmt.setInt(2, busScheduleId);
            stmt.setInt(3, seatsToReduce);
            
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error updating seat availability: " + e.getMessage());
            return false;
        }
    }
    
    // Get bus schedule by ID
    public BusRouteInfo getBusScheduleById(int busScheduleId) {
        String sql = "SELECT br.route_id, br.start_location, br.end_location, br.duration, " +
             "br.travel_date, bs.bus_schedule_id, bs.timing, bs.seat_available, " +
             "bs.cost, bd.bus_id, bd.register_no, bd.seating_type, bd.total_seats " +
             "FROM bus_routes br " +
             "JOIN bus_schedules bs ON br.bus_schedule_id = bs.bus_schedule_id " +
             "JOIN bus_details bd ON bs.bus_id = bd.bus_id " +
             "WHERE bs.bus_schedule_id = ?";

        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, busScheduleId);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                BusRouteInfo route = new BusRouteInfo();
                route.setRouteId(rs.getInt("route_id"));
                route.setStartLocation(rs.getString("start_location"));
                route.setEndLocation(rs.getString("end_location"));
                route.setDuration(rs.getString("duration"));
                route.setTravelDate(rs.getDate("travel_date"));
                route.setBusScheduleId(rs.getInt("bus_schedule_id"));
                route.setTiming(rs.getString("timing"));
                route.setSeatAvailable(rs.getInt("seat_available"));
                route.setCost(rs.getDouble("cost"));
                route.setBusId(rs.getInt("bus_id"));
                route.setRegisterNo(rs.getString("register_no"));
                route.setSeatingType(rs.getString("seating_type"));
                route.setTotalSeats(rs.getInt("total_seats"));
                
                return route;
            }
        } catch (SQLException e) {
            System.err.println("Error getting bus schedule: " + e.getMessage());
        }
        return null;
    }
}