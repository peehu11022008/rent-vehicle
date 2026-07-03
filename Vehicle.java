public abstract class Vehicle implements RentalOperations {

    protected String vehicleID;
    protected String licensePlate;
    protected String vehicleType;
    protected String brand;
    protected String location;
    protected double dailyRate;
    protected boolean isAvailable;
    protected boolean isServiced;
    protected boolean isCleaned;

    public Vehicle(String vehicleID, String licensePlate, String vehicleType,
                   String brand, String location, double dailyRate,
                   boolean isAvailable, boolean isServiced, boolean isCleaned) {
        this.vehicleID    = vehicleID;
        this.licensePlate = licensePlate;
        this.vehicleType  = vehicleType;
        this.brand        = brand;
        this.location     = location;
        this.dailyRate    = dailyRate;
        this.isAvailable  = isAvailable;
        this.isServiced   = isServiced;
        this.isCleaned    = isCleaned;
    }

    @Override
    public boolean isReadyForRental() {
        return isAvailable && isServiced && isCleaned;
    }

    public String getVehicleID()    { return vehicleID; }
    public String getLicensePlate() { return licensePlate; }
    public String getVehicleType()  { return vehicleType; }
    public String getBrand()        { return brand; }
    public String getLocation()     { return location; }
    public double getDailyRate()    { return dailyRate; }
    public boolean isAvailable()    { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
}