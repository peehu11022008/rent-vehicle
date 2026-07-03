import java.util.*;
import java.util.stream.Collectors;

public class SearchService {

    private static final String[] LOCATIONS = {"Pune", "Mumbai", "Jaipur", "Delhi"};

    public static String pickLocation(Scanner sc) {
        System.out.println("\n  Select city:");
        for (int i = 0; i < LOCATIONS.length; i++)
            System.out.println("  " + (i + 1) + ". " + LOCATIONS[i]);
        System.out.print("  Choice: ");
        int idx = InputHelper.readInt(sc);
        if (idx < 1 || idx > LOCATIONS.length) { System.out.println("  Defaulting to Pune."); return "Pune"; }
        return LOCATIONS[idx - 1];
    }

    public static List<Car> searchCars(Scanner sc, VehicleManager<Vehicle> manager,
                                       boolean[] outAC, boolean[] outDriver) {
        System.out.println("\n========== CAR SEARCH ==========");
        String location = pickLocation(sc);

        System.out.println("\n  Car types:");
        Car.CarType[] types = Car.CarType.values();
        for (int i = 0; i < types.length; i++)
            System.out.println("  " + (i + 1) + ". " + types[i].name().replace("_", " "));
        System.out.println("  " + (types.length + 1) + ". Any");
        System.out.print("  Choice: ");
        int tc = InputHelper.readInt(sc);
        Car.CarType selectedType = (tc >= 1 && tc <= types.length) ? types[tc - 1] : null;

        System.out.print("\n  Number of passengers (incl. yourself): ");
        int passengers = InputHelper.readInt(sc);

        System.out.print("  Max budget per day (Rs.): ");
        double budget = InputHelper.readDouble(sc);

        boolean wantAC     = InputHelper.readYesNo(sc, "  Want AC?");
        boolean wantDriver = InputHelper.readYesNo(sc, "  Want a driver?");
        outAC[0]     = wantAC;
        outDriver[0] = wantDriver;

        List<Car> all = manager.getByType(Car.class);
        List<Car> results = all.stream()
            .filter(c -> c.getLocation().equalsIgnoreCase(location))
            .filter(c -> selectedType == null || c.getCarType() == selectedType)
            .filter(c -> c.getSeatCapacity() >= passengers)
            .filter(c -> !wantAC || (c.hasAC() && c.isAcFunctional()))
            .filter(c -> c.isAvailable())
            .filter(c -> {
                double rate = c.getDailyRate()
                    + (wantAC && c.hasAC() ? Car.AC_SURCHARGE : 0)
                    + (wantDriver ? Car.DRIVER_SURCHARGE : 0);
                return rate <= budget;
            })
            .sorted(Comparator.comparingInt(Car::getSeatCapacity)
                .thenComparingDouble(Car::getDailyRate))
            .collect(Collectors.toList());

        System.out.println("\n========== AVAILABLE CARS ==========");
        if (results.isEmpty()) {
            System.out.println("  No cars match your criteria.");
        } else {
            System.out.printf("  %-3s %-20s %-14s %-16s %-6s %-5s %-12s%n",
                "#", "Brand", "Plate", "Type", "Seats", "AC", "Rate/Day");
            System.out.println("  " + "-".repeat(80));
            int i = 1;
            for (Car c : results) {
                double rate = c.getDailyRate()
                    + (wantAC && c.hasAC() ? Car.AC_SURCHARGE : 0)
                    + (wantDriver ? Car.DRIVER_SURCHARGE : 0);
                System.out.printf("  %-3d %-20s %-14s %-16s %-6d %-5s Rs.%-9.0f%n",
                    i++, c.getBrand(), c.getLicensePlate(),
                    c.getCarType().name().replace("_", " "),
                    c.getSeatCapacity(),
                    (c.hasAC() && c.isAcFunctional()) ? "Yes" : "No",
                    rate);
                if (!c.getLuxuryFeatures().isEmpty())
                    System.out.println("       Features: " + c.getLuxuryFeatures());
            }
        }

        List<Car> rented = all.stream()
            .filter(c -> c.getLocation().equalsIgnoreCase(location) && !c.isAvailable())
            .collect(Collectors.toList());
        if (!rented.isEmpty()) {
            System.out.println("\n  --- Currently RENTED in " + location + " ---");
            rented.forEach(c -> System.out.println("    [X] " + c.getBrand()
                + " [" + c.getLicensePlate() + "] — RENTED"));
        }
        return results;
    }

    public static List<Bike> searchBikes(Scanner sc, VehicleManager<Vehicle> manager) {
        System.out.println("\n========== BIKE SEARCH ==========");
        String location = pickLocation(sc);

        System.out.println("\n  Bike types:");
        Bike.BikeType[] types = Bike.BikeType.values();
        for (int i = 0; i < types.length; i++)
            System.out.println("  " + (i + 1) + ". " + types[i].name());
        System.out.println("  " + (types.length + 1) + ". Any");
        System.out.print("  Choice: ");
        int tc = InputHelper.readInt(sc);
        Bike.BikeType selectedType = (tc >= 1 && tc <= types.length) ? types[tc - 1] : null;

        System.out.print("\n  Max budget per day (Rs.): ");
        double budget = InputHelper.readDouble(sc);

        List<Bike> results = manager.getByType(Bike.class).stream()
            .filter(b -> b.getLocation().equalsIgnoreCase(location))
            .filter(b -> selectedType == null || b.getBikeType() == selectedType)
            .filter(b -> b.getDailyRate() <= budget)
            .filter(b -> b.isAvailable())
            .sorted(Comparator.comparingDouble(Bike::getDailyRate))
            .collect(Collectors.toList());

        System.out.println("\n========== AVAILABLE BIKES ==========");
        if (results.isEmpty()) {
            System.out.println("  No bikes match your criteria.");
        } else {
            System.out.printf("  %-3s %-20s %-14s %-12s %-10s %-9s%n",
                "#", "Brand", "Plate", "Type", "Engine", "Rate/Day");
            System.out.println("  " + "-".repeat(72));
            int i = 1;
            for (Bike b : results)
                System.out.printf("  %-3d %-20s %-14s %-12s %-10s Rs.%-9.0f%n",
                    i++, b.getBrand(), b.getLicensePlate(),
                    b.getBikeType().name(),
                    b.getEngineCapacity() == 0 ? "Electric" : b.getEngineCapacity() + "cc",
                    b.getDailyRate());
        }
        return results;
    }

    public static List<Truck> searchTrucks(Scanner sc, VehicleManager<Vehicle> manager,
                                            boolean[] outDriver) {
        System.out.println("\n========== TRUCK SEARCH ==========");
        String location = pickLocation(sc);

        System.out.println("\n  Truck types:");
        Truck.TruckType[] types = Truck.TruckType.values();
        for (int i = 0; i < types.length; i++)
            System.out.println("  " + (i + 1) + ". " + types[i].name().replace("_", " "));
        System.out.println("  " + (types.length + 1) + ". Any");
        System.out.print("  Choice: ");
        int tc = InputHelper.readInt(sc);
        Truck.TruckType selectedType = (tc >= 1 && tc <= types.length) ? types[tc - 1] : null;

        System.out.print("\n  Load to carry (tonnes): ");
        double requiredLoad = InputHelper.readDouble(sc);

        System.out.print("  Max budget per day (Rs.): ");
        double budget = InputHelper.readDouble(sc);

        boolean wantDriver = InputHelper.readYesNo(sc, "  Want a driver?");
        outDriver[0] = wantDriver;

        List<Truck> results = manager.getByType(Truck.class).stream()
            .filter(t -> t.getLocation().equalsIgnoreCase(location))
            .filter(t -> selectedType == null || t.getTruckType() == selectedType)
            .filter(t -> t.checkLoadCapacity(requiredLoad))
            .filter(t -> t.isAvailable())
            .filter(t -> (t.getDailyRate() + (wantDriver ? Truck.DRIVER_SURCHARGE : 0)) <= budget)
            .sorted(Comparator.comparingDouble(Truck::getLoadCapacityTons))
            .collect(Collectors.toList());

        System.out.println("\n========== AVAILABLE TRUCKS ==========");
        if (results.isEmpty()) {
            System.out.println("  No trucks match your criteria.");
        } else {
            System.out.printf("  %-3s %-20s %-14s %-16s %-8s %-14s %-9s%n",
                "#", "Brand", "Plate", "Type", "Load", "Cargo", "Rate/Day");
            System.out.println("  " + "-".repeat(90));
            int i = 1;
            for (Truck t : results) {
                double rate = t.getDailyRate() + (wantDriver ? Truck.DRIVER_SURCHARGE : 0);
                System.out.printf("  %-3d %-20s %-14s %-16s %-8s %-14s Rs.%-9.0f%n",
                    i++, t.getBrand(), t.getLicensePlate(),
                    t.getTruckType().name().replace("_", " "),
                    t.getLoadCapacityTons() + "T",
                    t.getCargoType(), rate);
            }
        }

        List<Truck> rented = manager.getByType(Truck.class).stream()
            .filter(t -> t.getLocation().equalsIgnoreCase(location) && !t.isAvailable())
            .collect(Collectors.toList());
        if (!rented.isEmpty()) {
            System.out.println("\n  --- Currently RENTED Trucks in " + location + " ---");
            rented.forEach(t -> System.out.println("    [X] " + t.getBrand()
                + " [" + t.getLicensePlate() + "] — RENTED"));
        }
        return results;
    }
}