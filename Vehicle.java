// Abstract class for vehicles
public abstract class Vehicle {
    protected String driverName;
    protected String vehicleType;
    protected String licensePlate;
    protected boolean isAvailable;

    public Vehicle(String driverName, String vehicleType, String licensePlate) {
        this.driverName = driverName;
        this.vehicleType = vehicleType;
        this.licensePlate = licensePlate;
        this.isAvailable = true;
    }

    
    public abstract double getBaseFare();

    
    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getVehicleInfo() {
        return String.format("Driver: %s\nType: %s\nPlate: %s\nAvailable: %s",
                           driverName, vehicleType, licensePlate, isAvailable ? "Yes" : "No");
    }
}