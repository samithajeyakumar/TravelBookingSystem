import java.sql.Date;
import java.sql.Timestamp;

public class TicketInfo {
    private int ticketId;
    private int seatNumber;
    private Timestamp bookingDate;
    private String status;
    private String startLocation;
    private String endLocation;
    private String duration;
    private Date travelDate;
    private String timing;
    private double cost;
    private String registerNo;
    
    // Constructors
    public TicketInfo() {}
    
    // Getters and Setters
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }
    
    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
    
    public Timestamp getBookingDate() { return bookingDate; }
    public void setBookingDate(Timestamp bookingDate) { this.bookingDate = bookingDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    
    public String getEndLocation() { return endLocation; }
    public void setEndLocation(String endLocation) { this.endLocation = endLocation; }
    
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    
    public Date getTravelDate() { return travelDate; }
    public void setTravelDate(Date travelDate) { this.travelDate = travelDate; }
    
    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }
    
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    
    public String getRegisterNo() { return registerNo; }
    public void setRegisterNo(String registerNo) { this.registerNo = registerNo; }
    
    @Override
    public String toString() {
        return String.format("Ticket ID: %d | Seat: %d | %s → %s | Date: %s | Time: %s | Cost: ₹%.2f | Status: %s",
                ticketId, seatNumber, startLocation, endLocation, travelDate, timing, cost, status);
    }
}