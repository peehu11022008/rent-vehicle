public class Bike extends Vehicle {

    public enum BikeType { STANDARD, SPORTS, CRUISER, SCOOTER }

    public static final double INSURANCE_PER_DAY = 150.0;

    private int engineCapacity;
    private BikeType bikeType;

    public Bike(String vehicleID, String licensePlate, String brand,
                BikeType bikeType, int engineCapacity, String location,
                double dailyRate, boolean isAvailable,
                boolean isServiced, boolean isCleaned) {
        super(vehicleID, licensePlate, "Bike", brand, location,
              dailyRate, isAvailable, isServiced, isCleaned);
        this.bikeType       = bikeType;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }

    public double calculateRentalCost(int days, boolean withInsurance) {
        double cost = calculateRentalCost(days);
        if (withInsurance) cost += INSURANCE_PER_DAY * days;
        return cost;
    }

    @Override
    public void displayDetails() {
        System.out.printf("  [BIKE] %-18s | Plate: %-13s | Type: %-10s | Engine: %-8s | Rate: Rs.%.0f/day | Location: %s%n",
            brand, licensePlate, bikeType.name(),
            engineCapacity == 0 ? "Electric" : engineCapacity + "cc",
            dailyRate, location);
    }

    public BikeType getBikeType()  { return bikeType; }
    public int getEngineCapacity() { return engineCapacity; }
}