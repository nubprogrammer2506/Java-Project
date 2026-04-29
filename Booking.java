import java.time.LocalDateTime;

// Base class for bookings
public class Booking {
    protected String name;
    protected String pickup;
    protected String drop;
    protected String driver;
    protected double fare;
    protected LocalDateTime bookingTime;

    public Booking(String name, String pickup, String drop, String driver, double fare) {
        this.name = name;
        this.pickup = pickup;
        this.drop = drop;
        this.driver = driver;
        this.fare = fare;
        this.bookingTime = LocalDateTime.now();
    }

    // Getters and setters - encapsulation
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPickup() { return pickup; }
    public void setPickup(String pickup) { this.pickup = pickup; }

    public String getDrop() { return drop; }
    public void setDrop(String drop) { this.drop = drop; }

    public String getDriver() { return driver; }
    public void setDriver(String driver) { this.driver = driver; }

    public double getFare() { return fare; }
    public void setFare(double fare) { this.fare = fare; }

    public LocalDateTime getBookingTime() { return bookingTime; }

    // Method to calculate fare - can be overridden
    public double calculateFare() {
        return fare;
    }

    // Method to display booking details
    public String getBookingDetails() {
        return String.format("Name: %s\nPickup: %s\nDrop: %s\nDriver: %s\nFare: ₹%.2f\nTime: %s",
                           name, pickup, drop, driver, fare, bookingTime);
    }
}