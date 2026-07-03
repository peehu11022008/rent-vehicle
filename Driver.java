public class Driver {

    private static int counter = 3000;

    private String driverID;
    private String name;
    private String licenseNumber;
    private boolean availability;

    public Driver(String name, String licenseNumber, boolean availability) {
        this.driverID      = "DRV" + (++counter);
        this.name          = name;
        this.licenseNumber = licenseNumber;
        this.availability  = availability;
    }

    public void assignDriver(String rentalID) {
        if (availability) {
            this.availability = false;
            System.out.println("  Driver " + name + " [" + driverID + "] assigned to Rental " + rentalID);
        } else {
            System.out.println("  Driver " + name + " is currently unavailable.");
        }
    }

    public boolean checkAvailability() { return availability; }
    public String getName()            { return name; }
    public String getDriverID()        { return driverID; }
}