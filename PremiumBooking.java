// Subclass for premium bookings
public class PremiumBooking extends Booking {
    private static final double PREMIUM_SURCHARGE = 100.0;
    private boolean hasLuxuryCar;

    public PremiumBooking(String name, String pickup, String drop, String driver, double baseFare, boolean hasLuxuryCar) {
        super(name, pickup, drop, driver, baseFare);
        this.hasLuxuryCar = hasLuxuryCar;
    }

    // Overridden method
    @Override
    public double calculateFare() {
        double totalFare = super.calculateFare() + PREMIUM_SURCHARGE;
        if (hasLuxuryCar) {
            totalFare += 50.0; // Additional luxury surcharge
        }
        return totalFare;
    }

    // Additional method for premium features
    public boolean hasLuxuryCar() {
        return hasLuxuryCar;
    }

    @Override
    public String getBookingDetails() {
        return super.getBookingDetails() + String.format("\nType: Premium\nLuxury Car: %s",
                                                        hasLuxuryCar ? "Yes" : "No");
    }
}