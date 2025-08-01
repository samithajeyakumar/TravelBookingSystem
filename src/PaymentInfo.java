import java.sql.Timestamp;

public class PaymentInfo {
    private int paymentId;
    private int ticketId;
    private double amount;
    private String paymentStatus;
    private Timestamp paymentDate;
    
    // Constructors
    public PaymentInfo() {}
    
    // Getters and Setters
    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }
    
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    public Timestamp getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Timestamp paymentDate) { this.paymentDate = paymentDate; }
    
    @Override
    public String toString() {
        return String.format("Payment ID: %d | Amount: ₹%.2f | Status: %s | Date: %s",
                paymentId, amount, paymentStatus, paymentDate);
    }
}