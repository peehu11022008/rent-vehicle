import java.util.Scanner;

public class CityRideApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleManager<Vehicle> manager = new VehicleManager<>();

        // Load vehicle data from file
        VehicleData.loadAllVehicles(manager, "vehicles.txt");

        System.out.println("==========================================");
        System.out.println("    WELCOME TO CITYRIDE VEHICLE RENTALS   ");
        System.out.println("==========================================");

        User user = UserService.registerUser(scanner);

        boolean running = true;
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Search & Rent a Vehicle");
            System.out.println("2. View My Rental History");
            System.out.println("3. Return a Vehicle");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            switch (InputHelper.readInt(scanner)) {
                case 1 -> RentalService.searchAndRent(scanner, user, manager);
                case 2 -> RentalService.viewHistory(user);
                case 3 -> RentalService.returnVehicle(scanner, user, manager);
                case 4 -> { System.out.println("Goodbye!"); running = false; }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}