import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {

    private static int counter = 5000;

    private String rentalID;
    private User user;
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate actualReturn;
    private int duration;
    private double totalCost;
    private boolean withDriver;
    private boolean withAC;
    private boolean active;
    private RentalAgreement agreement;

    public class Bill {
        private static final double LATE_FEE_PER_DAY   = 500.0;
        private static final double DISCOUNT_PCT_4PLUS = 0.05;

        public double calculateFine(long lateDays) {
            return lateDays * LATE_FEE_PER_DAY;
        }

        public double applyDiscount(double amount, int days) {
            if (days >= 4) {
                System.out.printf("  [+] 5%% loyalty discount applied for %d-day rental.%n", days);
                return amount * (1 - DISCOUNT_PCT_4PLUS);
            }
            return amount;
        }

        public void printBill(long lateDays) {
            double fine       = calculateFine(lateDays);
            double discounted = applyDiscount(totalCost, duration);
            double payable    = discounted + fine;

            System.out.println("\n========== FINAL BILL ==========");
            System.out.println("Rental ID     : " + rentalID);
            System.out.println("Customer      : " + user.getName());
            System.out.println("Vehicle       : " + vehicle.getBrand()
                               + " [" + vehicle.getLicensePlate() + "]");
            System.out.println("Start Date    : " + startDate);
            System.out.println("End Date      : " + endDate);
            System.out.println("Actual Return : " + actualReturn);
            System.out.printf("Base Cost     : Rs.%.2f (%d days)%n", totalCost, duration);
            if (fine > 0)
                System.out.printf("Late Fine     : Rs.%.2f (%d late days)%n", fine, lateDays);
            System.out.printf("TOTAL PAYABLE : Rs.%.2f%n", payable);
            System.out.println("=================================");
        }
    }

    public Rental(User user, Vehicle vehicle, LocalDate startDate, LocalDate endDate,
                  double totalCost, boolean withDriver, boolean withAC) {
        this.rentalID   = "RNT" + (++counter);
        this.user       = user;
        this.vehicle    = vehicle;
        this.startDate  = startDate;
        this.endDate    = endDate;
        this.duration   = (int) ChronoUnit.DAYS.between(startDate, endDate);
        this.totalCost  = totalCost;
        this.withDriver = withDriver;
        this.withAC     = withAC;
        this.active     = true;
        this.agreement  = new RentalAgreement(this.rentalID);
    }

    public long calculateLateDays() {
        if (actualReturn == null || !actualReturn.isAfter(endDate)) return 0;
        return ChronoUnit.DAYS.between(endDate, actualReturn);
    }

    public void closeRental(LocalDate returnDate) {
        this.actualReturn = returnDate;
        this.active       = false;
        vehicle.setAvailable(true);
        new Bill().printBill(calculateLateDays());
        agreement.displayClauses();
    }

    public void printSummary() {
        System.out.printf("  %-8s | %-13s | %-18s | %s to %s | Rs.%.0f | %s%n",
            rentalID, vehicle.getLicensePlate(), vehicle.getBrand(),
            startDate, endDate, totalCost,
            active ? "ACTIVE" : "RETURNED on " + actualReturn);
    }

    public String getRentalID()   { return rentalID; }
    public Vehicle getVehicle()   { return vehicle; }
    public boolean isActive()     { return active; }
    public LocalDate getEndDate() { return endDate; }
}