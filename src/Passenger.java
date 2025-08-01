import java.util.Scanner;

public class Passenger {
    private int passengerId;
    private String name;
    private int age;
    private char gender;
    private String email;
    private String username;
    private String password;
    
    // Constructors
    public Passenger() {}
    
    public Passenger(int passengerId, String name, int age, char gender, 
                    String email, String username, String password) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.username = username;
        this.password = password;
    }
    
    // Getters and Setters
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public char getGender() { return gender; }
    public void setGender(char gender) { this.gender = gender; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    // Create account interactively
    public static Passenger createAccountInteractive() {
        Scanner scanner = new Scanner(System.in);
        Passenger passenger = new Passenger();
        
        System.out.println("=== Create New Account ===");
        System.out.print("Enter your name: ");
        passenger.setName(scanner.nextLine());
        
        System.out.print("Enter your age: ");
        passenger.setAge(scanner.nextInt());
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter your gender (M/F): ");
        passenger.setGender(scanner.nextLine().charAt(0));
        
        System.out.print("Enter your email: ");
        passenger.setEmail(scanner.nextLine());
        
        System.out.print("Enter your username: ");
        passenger.setUsername(scanner.nextLine());
        
        System.out.print("Enter your password: ");
        passenger.setPassword(scanner.nextLine());
        
        return passenger;
    }
    
    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId=" + passengerId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}