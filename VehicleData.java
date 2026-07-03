import java.io.*;
import java.util.*;

public class VehicleData {

    public static void loadAllVehicles(VehicleManager<Vehicle> manager, String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] p = line.split(",");
                String type = p[0].trim();

                try {
                    switch (type) {
                        case "CAR"   -> manager.addVehicle(parseCar(p));
                        case "BIKE"  -> manager.addVehicle(parseBike(p));
                        case "TRUCK" -> manager.addVehicle(parseTruck(p));
                        default      -> System.out.println("  [!] Unknown type on line " + lineNum + ": " + type);
                    }
                } catch (Exception e) {
                    System.out.println("  [!] Error parsing line " + lineNum + ": " + e.getMessage());
                }
            }
            System.out.println("  [OK] Vehicle data loaded from: " + filePath);
        } catch (FileNotFoundException e) {
            System.out.println("  [ERROR] vehicles.txt not found at: " + filePath);
            System.out.println("  Make sure vehicles.txt is in the same folder as the .java files.");
            System.exit(1);
        } catch (IOException e) {
            System.out.println("  [ERROR] Failed to read vehicles.txt: " + e.getMessage());
            System.exit(1);
        }
    }

    // CAR line format:
    // CAR, id, plate, brand, carType, location, dailyRate, hasAC, acFunctional, seats, features, available, serviced, cleaned
    private static Car parseCar(String[] p) {
        String id            = p[1].trim();
        String plate         = p[2].trim();
        String brand         = p[3].trim();
        Car.CarType carType  = Car.CarType.valueOf(p[4].trim());
        String location      = p[5].trim();
        double rate          = Double.parseDouble(p[6].trim());
        boolean hasAC        = Boolean.parseBoolean(p[7].trim());
        boolean acFunc       = Boolean.parseBoolean(p[8].trim());
        int seats            = Integer.parseInt(p[9].trim());
        String features      = p[10].trim().replace("-", ", ");
        boolean available    = Boolean.parseBoolean(p[11].trim());
        boolean serviced     = Boolean.parseBoolean(p[12].trim());
        boolean cleaned      = Boolean.parseBoolean(p[13].trim());

        return new Car(id, plate, brand, carType, location, rate,
                       hasAC, acFunc, seats, features, available, serviced, cleaned);
    }

    // BIKE line format:
    // BIKE, id, plate, brand, bikeType, engineCC, location, dailyRate, available, serviced, cleaned
    private static Bike parseBike(String[] p) {
        String id              = p[1].trim();
        String plate           = p[2].trim();
        String brand           = p[3].trim();
        Bike.BikeType bikeType = Bike.BikeType.valueOf(p[4].trim());
        int engine             = Integer.parseInt(p[5].trim());
        String location        = p[6].trim();
        double rate            = Double.parseDouble(p[7].trim());
        boolean available      = Boolean.parseBoolean(p[8].trim());
        boolean serviced       = Boolean.parseBoolean(p[9].trim());
        boolean cleaned        = Boolean.parseBoolean(p[10].trim());

        return new Bike(id, plate, brand, bikeType, engine, location,
                        rate, available, serviced, cleaned);
    }

    // TRUCK line format:
    // TRUCK, id, plate, brand, truckType, loadTons, cargoType, location, dailyRate, available, serviced, cleaned, brakesChecked
    private static Truck parseTruck(String[] p) {
        String id                  = p[1].trim();
        String plate               = p[2].trim();
        String brand               = p[3].trim();
        Truck.TruckType truckType  = Truck.TruckType.valueOf(p[4].trim());
        double load                = Double.parseDouble(p[5].trim());
        String cargo               = p[6].trim();
        String location            = p[7].trim();
        double rate                = Double.parseDouble(p[8].trim());
        boolean available          = Boolean.parseBoolean(p[9].trim());
        boolean serviced           = Boolean.parseBoolean(p[10].trim());
        boolean cleaned            = Boolean.parseBoolean(p[11].trim());
        boolean brakes             = Boolean.parseBoolean(p[12].trim());

        return new Truck(id, plate, brand, truckType, load, cargo, location,
                         rate, available, serviced, cleaned, brakes);
    }
}