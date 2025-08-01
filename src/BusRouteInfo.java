import java.sql.Date;

public class BusRouteInfo {
    private int routeId;
    private String startLocation;
    private String endLocation;
    private String duration;
    private Date travelDate;
    private int busScheduleId;
    private String timing;
    private int seatAvailable;
    private double cost;
    private int busId;
    private String registerNo;
    private String seatingType;
    private int totalSeats;
    
    // Constructors
    public BusRouteInfo() {}
    
    // Getters and Setters
    public int getRouteId() { return routeId; }
    public void setRouteId(int routeId) { this.routeId = routeId; }
    
    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    
    public String getEndLocation() { return endLocation; }
    public void setEndLocation(String endLocation) { this.endLocation = endLocation; }
    
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    
    public Date getTravelDate() { return travelDate; }
    public void setTravelDate(Date travelDate) { this.travelDate = travelDate; }
    
    public int getBusScheduleId() { return busScheduleId; }
    public void setBusScheduleId(int busScheduleId) { this.busScheduleId = busScheduleId; }
    
    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }
    
    public int getSeatAvailable() { return seatAvailable; }
    public void setSeatAvailable(int seatAvailable) { this.seatAvailable = seatAvailable; }
    
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    
    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }
    
    public String getRegisterNo() { return registerNo; }
    public void setRegisterNo(String registerNo) { this.registerNo = registerNo; }
    
    public String getSeatingType() { return seatingType; }
    public void setSeatingType(String seatingType) { this.seatingType = seatingType; }
    
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    
    @Override
    public String toString() {
        return String.format("Schedule ID: %d | %s → %s | Duration: %s | Time: %s | Cost: ₹%.2f | Seats Available: %d | Type: %s",
                busScheduleId, startLocation, endLocation, duration, timing, cost, seatAvailable, seatingType);
    }
}