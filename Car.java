public class Car extends Vehicle {

    public enum CarType {
        SMALL_CAR, SEDAN, LUXURY_SEDAN, SUV, LUXURY_SUV, HATCHBACK, CONVERTIBLE
    }

    public static final double AC_SURCHARGE     = 500.0;
    public static final double DRIVER_SURCHARGE = 700.0;

    private CarType carType;
    private boolean hasAC;
    private boolean acFunctional;
    private int seatCapacity;
    private String luxuryFeatures;

    public Car(String vehicleID, String licensePlate, String brand,
               CarType carType, String location, double dailyRate,
               boolean hasAC, boolean acFunctional, int seatCapacity,
               String luxuryFeatures, boolean isAvailable,
               boolean isServiced, boolean isCleaned) {
        super(vehicleID, licensePlate, "Car", brand, location,
              dailyRate, isAvailable, isServiced, isCleaned);
        this.carType        = carType;
        this.hasAC          = hasAC;
        this.acFunctional   = acFunctional;
        this.seatCapacity   = seatCapacity;
        this.luxuryFeatures = luxuryFeatures;
    }

    @Override
    public double calculateRentalCost(int days) {
        double base = dailyRate * days;
        if (hasAC && acFunctional) base += AC_SURCHARGE * days;
        return base;
    }

    public double calculateRentalCost(int days, boolean withDriver) {
        double cost = calculateRentalCost(days);
        if (withDriver) cost += DRIVER_SURCHARGE * days;
        return cost;
    }

    public double calculateRentalCost(int days, boolean withDriver, boolean useAC) {
        double base = dailyRate * days;
        if (useAC && hasAC && acFunctional) base += AC_SURCHARGE * days;
        if (withDriver) base += DRIVER_SURCHARGE * days;
        return base;
    }

    @Override
    public void displayDetails() {
        System.out.printf("  [CAR] %-18s | Plate: %-13s | Type: %-14s | Seats: %d | AC: %-3s | Rate: Rs.%.0f/day | Location: %s%n",
            brand, licensePlate, carType.name().replace("_", " "),
            seatCapacity, (hasAC && acFunctional) ? "Yes" : "No",
            dailyRate, location);
        if (!luxuryFeatures.isEmpty())
            System.out.println("         Features: " + luxuryFeatures);
    }

    public CarType getCarType()       { return carType; }
    public boolean hasAC()            { return hasAC; }
    public boolean isAcFunctional()   { return acFunctional; }
    public int getSeatCapacity()      { return seatCapacity; }
    public String getLuxuryFeatures() { return luxuryFeatures; }
}