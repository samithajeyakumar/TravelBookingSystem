import java.util.List;
import java.util.Scanner;

public class TravelBookingSystemDB {
    private static PassengerDAO passengerDAO = new PassengerDAO();
    private static BusRouteDAO busRouteDAO = new BusRouteDAO();
    private static TicketDAO ticketDAO = new TicketDAO();
    private static PaymentDAO paymentDAO = new PaymentDAO();
    private static Scanner scanner = new Scanner(System.in);
    private static Passenger currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("=== Welcome to Travel Booking System ===");
        System.out.println("Database-powered booking system");
        
        try {
            // Test database connection
            if (DatabaseConnection.getConnection() != null) {
                System.out.println("✓ Database connected successfully!");
            } else {
                System.out.println("✗ Database connection failed!");
                return;
            }
            
            mainMenu();
        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection();
            scanner.close();
        }
    }
    
    private static void mainMenu() {
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    loginUser();
                    break;
                case 2:
                    registerUser();
                    break;
                case 3:
                    System.out.println("Thank you for using Travel Booking System!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private static void loginUser() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        currentUser = passengerDAO.authenticate(username, password);
        
        if (currentUser != null) {
            System.out.println("✓ Login successful! Welcome, " + currentUser.getName());
            userMenu();
        } else {
            System.out.println("✗ Invalid credentials. Please try again.");
            handleForgotPassword(username);
        }
    }
    
    private static void handleForgotPassword(String username) {
        System.out.println("\n1. Forgot Password");
        System.out.println("2. Try Again");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 1) {
            System.out.print("Enter new password: ");
            String newPassword = scanner.nextLine();
            System.out.print("Confirm password: ");
            String confirmPassword = scanner.nextLine();
            
            if (newPassword.equals(confirmPassword)) {
                if (passengerDAO.updatePassword(username, newPassword)) {
                    System.out.println("✓ Password updated successfully!");
                } else {
                    System.out.println("✗ Password update failed. Username may not exist.");
                }
            } else {
                System.out.println("✗ Passwords don't match!");
            }
        }
    }
    
    private static void registerUser() {
        System.out.println("\n=== REGISTER NEW USER ===");
        Passenger newPassenger = Passenger.createAccountInteractive();
        
        if (passengerDAO.createAccount(newPassenger)) {
            System.out.println("✓ Account created successfully!");
            System.out.println("Please login with your new credentials.");
        } else {
            System.out.println("✗ Registration failed. Username or email might already exist.");
        }
    }
    
    private static void userMenu() {
        while (true) {
            System.out.println("\n=== USER MENU ===");
            System.out.println("1. Search Routes");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Account Settings");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    searchRoutes();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    viewMyTickets();
                    break;
                case 4:
                    cancelTicket();
                    break;
                case 5:
                    accountSettings();
                    break;
                case 6:
                    currentUser = null;
                    System.out.println("✓ Logged out successfully!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private static void searchRoutes() {
        System.out.println("\n=== SEARCH ROUTES ===");
        System.out.print("Enter departure city: ");
        String departure = scanner.nextLine();
        System.out.print("Enter destination city: ");
        String destination = scanner.nextLine();
        
        List<BusRouteInfo> routes = busRouteDAO.searchRoutes(departure, destination);
        
        if (routes.isEmpty()) {
            System.out.println("No routes found for " + departure + " → " + destination);
        } else {
            System.out.println("\nAvailable Routes (sorted by cost):");
            System.out.println("=".repeat(80));
            for (BusRouteInfo route : routes) {
                System.out.println(route.toString());
            }
        }
    }
    
    private static void bookTicket() {
        System.out.println("\n=== BOOK TICKET ===");
        System.out.print("Enter Bus Schedule ID: ");
        int busScheduleId = scanner.nextInt();
        System.out.print("Enter number of tickets: ");
        int numberOfTickets = scanner.nextInt();
        scanner.nextLine();
        
        BusRouteInfo route = busRouteDAO.getBusScheduleById(busScheduleId);
        
        if (route == null) {
            System.out.println("✗ Invalid Bus Schedule ID!");
            return;
        }
        
        if (route.getSeatAvailable() < numberOfTickets) {
            System.out.println("✗ Only " + route.getSeatAvailable() + " seats available!");
            return;
        }
        
        System.out.println("\nRoute Details:");
        System.out.println(route.toString());
        System.out.printf("Total Cost: ₹%.2f\n", route.getCost() * numberOfTickets);
        
        System.out.print("Confirm booking? (Y/N): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("Y")) {
            for (int i = 0; i < numberOfTickets; i++) {
                int ticketId = ticketDAO.bookTicket(currentUser.getPassengerId(), busScheduleId);
                if (ticketId > 0) {
                    // Update seat availability
                    busRouteDAO.updateSeatAvailability(busScheduleId, 1);
                    
                    // Create payment record
                    paymentDAO.createPayment(ticketId, route.getCost());
                    
                    System.out.println("✓ Ticket booked! Ticket ID: " + ticketId);
                } else {
                    System.out.println("✗ Failed to book ticket " + (i + 1));
                }
            }
        } else {
            System.out.println("Booking cancelled.");
        }
    }
    
    private static void viewMyTickets() {
        System.out.println("\n=== MY TICKETS ===");
        List<TicketInfo> tickets = ticketDAO.getTicketsByPassenger(currentUser.getPassengerId());
        
        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
        } else {
            System.out.println("=".repeat(80));
            for (TicketInfo ticket : tickets) {
                System.out.println(ticket.toString());
            }
        }
    }
    
    private static void cancelTicket() {
        System.out.println("\n=== CANCEL TICKET ===");
        viewMyTickets();
        
        System.out.print("Enter Ticket ID to cancel: ");
        int ticketId = scanner.nextInt();
        scanner.nextLine();
        
        if (ticketDAO.cancelTicket(ticketId)) {
            System.out.println("✓ Ticket cancelled successfully!");
        } else {
            System.out.println("✗ Ticket cancellation failed. Check Ticket ID.");
        }
    }
    
    private static void accountSettings() {
        System.out.println("\n=== ACCOUNT SETTINGS ===");
        System.out.println("1. Change Password");
        System.out.println("2. Delete Account");
        System.out.println("3. Back to Main Menu");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                changePassword();
                break;
            case 2:
                deleteAccount();
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private static void changePassword() {
        System.out.print("Enter current password: ");
        String currentPassword = scanner.nextLine();
        
        if (!currentUser.getPassword().equals(currentPassword)) {
            System.out.println("✗ Current password is incorrect!");
            return;
        }
        
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();
        System.out.print("Confirm new password: ");
        String confirmPassword = scanner.nextLine();
        
        if (newPassword.equals(confirmPassword)) {
            if (passengerDAO.updatePassword(currentUser.getUsername(), newPassword)) {
                currentUser.setPassword(newPassword);
                System.out.println("✓ Password changed successfully!");
            } else {
                System.out.println("✗ Password change failed!");
            }
        } else {
            System.out.println("✗ Passwords don't match!");
        }
    }
    
    private static void deleteAccount() {
        System.out.print("Are you sure you want to delete your account? (YES/NO): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("YES")) {
            System.out.print("Enter your password to confirm: ");
            String password = scanner.nextLine();
            
            if (currentUser.getPassword().equals(password)) {
                if (passengerDAO.deleteAccount(currentUser.getPassengerId())) {
                    System.out.println("✓ Account deleted successfully!");
                    currentUser = null;
                    return; // Return to main menu
                } else {
                    System.out.println("✗ Account deletion failed!");
                }
            } else {
                System.out.println("✗ Incorrect password!");
            }
        } else {
            System.out.println("Account deletion cancelled.");
        }
    }
}