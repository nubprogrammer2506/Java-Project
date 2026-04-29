// Subclass of Vehicle
public class Bike extends Vehicle {
    private boolean hasHelmet;
    private String bikeModel;

    public Bike(String driverName, String licensePlate, String bikeModel, boolean hasHelmet) {
        super(driverName, "Bike", licensePlate);
        this.bikeModel = bikeModel;
        this.hasHelmet = hasHelmet;
    }

    @Override
    public double getBaseFare() {
        return 30.0; 
    }

    public boolean hasHelmet() {
        return hasHelmet;
    }

    public String getBikeModel() {
        return bikeModel;
    }

    @Override
    public String getVehicleInfo() {
        return super.getVehicleInfo() + String.format("\nModel: %s\nHelmet: %s",
                                                     bikeModel, hasHelmet ? "Yes" : "No");
    }
}