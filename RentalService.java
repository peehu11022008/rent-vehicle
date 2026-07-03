import java.time.LocalDate;
import java.util.*;

public class RentalService {

    public static void searchAndRent(Scanner sc, User user, VehicleManager<Vehicle> manager) {
        System.out.println("\n  Vehicle type:");
        System.out.println("  1. Car   2. Bike   3. Truck");
        System.out.print("  Choice: ");
        int choice = InputHelper.readInt(sc);

        switch (choice) {
            case 1 -> {
                boolean[] ac = {false}, driver = {false};
                List<Car> cars = SearchService.searchCars(sc, manager, ac, driver);
                if (!cars.isEmpty()) bookVehicle(sc, user, new ArrayList<>(cars), ac[0], driver[0]);
            }
            case 2 -> {
                List<Bike> bikes = SearchService.searchBikes(sc, manager);
                if (!bikes.isEmpty()) bookVehicle(sc, user, new ArrayList<>(bikes), false, false);
            }
            case 3 -> {
                boolean[] driver = {false};
                List<Truck> trucks = SearchService.searchTrucks(sc, manager, driver);
                if (!trucks.isEmpty()) bookVehicle(sc, user, new ArrayList<>(trucks), false, driver[0]);
            }
            default -> System.out.println("  Invalid choice.");
        }
    }

    private static void bookVehicle(Scanner sc, User user,
                                    List<Vehicle> options,
                                    boolean withAC, boolean withDriver) {
        System.out.print("\n  Enter vehicle number to book (0 to cancel): ");
        int sel = InputHelper.readInt(sc);
        if (sel == 0 || sel > options.size()) { System.out.println("  Cancelled."); return; }

        Vehicle v = options.get(sel - 1);

        if (!v.isReadyForRental()) {
            System.out.println("  This vehicle is not ready for rental. Choose another.");
            return;
        }

        System.out.print("  Number of rental days: ");
        int days = InputHelper.readInt(sc);
        if (days <= 0) { System.out.println("  Invalid days."); return; }

        double cost;
        if (v instanceof Car car) {
            cost = car.calculateRentalCost(days, withDriver, withAC);
        } else if (v instanceof Bike bike) {
            boolean ins = InputHelper.readYesNo(sc, "  Add insurance (Rs.150/day)?");
            cost = bike.calculateRentalCost(days, ins);
        } else if (v instanceof Truck truck) {
            System.out.print("  Actual load you will carry (tonnes): ");
            double load = InputHelper.readDouble(sc);
            cost = truck.calculateRentalCost(days, withDriver, load);
        } else {
            cost = v.calculateRentalCost(days);
        }

        System.out.println("\n  ---- BOOKING SUMMARY ----");
        v.displayDetails();
        System.out.printf("  Duration : %d days%n", days);
        System.out.printf("  Cost     : Rs.%.2f  (5%% discount applies for 4+ days at checkout)%n", cost);

        System.out.println("\n  Payment method: 1.Cash  2.Card  3.UPI  4.Net Banking");
        System.out.print("  Choice: ");
        int pm = InputHelper.readInt(sc);
        Payment.PaymentMethod method = switch (pm) {
            case 2 -> Payment.PaymentMethod.CARD;
            case 3 -> Payment.PaymentMethod.UPI;
            case 4 -> Payment.PaymentMethod.NET_BANKING;
            default -> Payment.PaymentMethod.CASH;
        };

        if (!InputHelper.readYesNo(sc, "  Confirm booking?")) {
            System.out.println("  Booking cancelled."); return;
        }

        Payment payment = new Payment(cost, method);
        if (!payment.processPayment()) { System.out.println("  Payment failed."); return; }
        payment.generateReceipt();

        LocalDate start = LocalDate.now();
        LocalDate end   = start.plusDays(days);
        Rental rental   = new Rental(user, v, start, end, cost, withDriver, withAC);
        user.addRental(rental);
        v.setAvailable(false);

        new Inspection(true, true, "").performInspection();
        new RentalAgreement(rental.getRentalID()).generateAgreement();

        if (withDriver) {
            Driver d = new Driver("Ramesh Kumar", "DL-3456789", true);
            d.assignDriver(rental.getRentalID());
        }

        System.out.println("\n  Booking confirmed! Rental ID: " + rental.getRentalID());
        System.out.println("  Vehicle : " + v.getBrand() + " [" + v.getLicensePlate() + "]");
        System.out.println("  Period  : " + start + " to " + end);
        System.out.println("  Safe travels!");
    }

    public static void viewHistory(User user) {
        System.out.println("\n========== RENTAL HISTORY [" + user.getName() + "] ==========");
        List<Rental> h = user.getRentalHistory();
        if (h.isEmpty()) { System.out.println("  No rentals found."); return; }
        System.out.printf("  %-8s %-14s %-20s %-12s %-12s %-10s%n",
            "ID", "Plate", "Brand", "Start", "End", "Status");
        System.out.println("  " + "-".repeat(80));
        h.forEach(Rental::printSummary);
    }

    public static void returnVehicle(Scanner sc, User user, VehicleManager<Vehicle> manager) {
        List<Rental> active = user.getRentalHistory().stream()
            .filter(Rental::isActive).toList();

        if (active.isEmpty()) { System.out.println("\n  No active rentals."); return; }

        System.out.println("\n========== ACTIVE RENTALS ==========");
        for (int i = 0; i < active.size(); i++) {
            System.out.print("  " + (i + 1) + ". ");
            active.get(i).printSummary();
        }

        System.out.print("  Select rental to return (0 to cancel): ");
        int sel = InputHelper.readInt(sc);
        if (sel == 0 || sel > active.size()) { System.out.println("  Cancelled."); return; }

        Rental rental = active.get(sel - 1);
        boolean damaged = InputHelper.readYesNo(sc, "  Any damage to the vehicle?");
        Inspection ins = new Inspection(false, false, damaged ? "Reported by customer" : "");
        if (damaged) ins.reportDamage("Customer-reported damage. Assessment pending.");
        ins.performInspection();

        rental.closeRental(LocalDate.now());
        System.out.println("  Vehicle returned. Thank you for choosing CityRide!");
    }
}