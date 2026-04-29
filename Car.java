// Subclass of Vehicle
public class Car extends Vehicle {
    private int seatingCapacity;
    private boolean hasAC;

    public Car(String driverName, String licensePlate, int seatingCapacity, boolean hasAC) {
        super(driverName, "Car", licensePlate);
        this.seatingCapacity = seatingCapacity;
        this.hasAC = hasAC;
    }

    @Override
    public double getBaseFare() {
        double baseFare = 50.0;
        if (hasAC) {
            baseFare += 20.0;
        }
        return baseFare;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public boolean hasAC() {
        return hasAC;
    }

    @Override
    public String getVehicleInfo() {
        return super.getVehicleInfo() + String.format("\nSeating: %d\nAC: %s",
                                                     seatingCapacity, hasAC ? "Yes" : "No");
    }
}