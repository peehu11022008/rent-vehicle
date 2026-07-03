public class Truck extends Vehicle {

    public enum TruckType { MINI_TRUCK, MEDIUM_TRUCK, HEAVY_TRUCK, TRAILER }

    public static final double DRIVER_SURCHARGE     = 1000.0;
    public static final double OVERLOAD_PENALTY_PCT = 0.20;

    private double loadCapacityTons;
    private String cargoType;
    private TruckType truckType;
    private boolean brakesChecked;

    public Truck(String vehicleID, String licensePlate, String brand,
                 TruckType truckType, double loadCapacityTons, String cargoType,
                 String location, double dailyRate,
                 boolean isAvailable, boolean isServiced, boolean isCleaned,
                 boolean brakesChecked) {
        super(vehicleID, licensePlate, "Truck", brand, location,
              dailyRate, isAvailable, isServiced, isCleaned);
        this.truckType        = truckType;
        this.loadCapacityTons = loadCapacityTons;
        this.cargoType        = cargoType;
        this.brakesChecked    = brakesChecked;
    }

    @Override
    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }

    public double calculateRentalCost(int days, boolean withDriver) {
        double cost = calculateRentalCost(days);
        if (withDriver) cost += DRIVER_SURCHARGE * days;
        return cost;
    }

    public double calculateRentalCost(int days, boolean withDriver, double actualLoadTons) {
        double cost = calculateRentalCost(days, withDriver);
        if (actualLoadTons > loadCapacityTons) {
            cost += cost * OVERLOAD_PENALTY_PCT;
            System.out.printf("  [!] Overload: %.1fT > rated %.1fT. 20%% penalty applied.%n",
                actualLoadTons, loadCapacityTons);
        }
        return cost;
    }

    @Override
    public boolean isReadyForRental() {
        return super.isReadyForRental() && brakesChecked;
    }

    public boolean checkLoadCapacity(double load) {
        return load <= loadCapacityTons;
    }

    @Override
    public void displayDetails() {
        System.out.printf("  [TRUCK] %-18s | Plate: %-13s | Type: %-14s | Load: %.1fT | Cargo: %-14s | Rate: Rs.%.0f/day | Location: %s%n",
            brand, licensePlate, truckType.name().replace("_", " "),
            loadCapacityTons, cargoType, dailyRate, location);
    }

    public TruckType getTruckType()     { return truckType; }
    public double getLoadCapacityTons() { return loadCapacityTons; }
    public String getCargoType()        { return cargoType; }
}