import java.util.Scanner;

public class UserService {

    public static User registerUser(Scanner scanner) {
        System.out.println("\n===== USER REGISTRATION =====");
        System.out.print("Enter your name: ");
        String name = InputHelper.readLine(scanner);

        System.out.print("Enter your age: ");
        int age = InputHelper.readInt(scanner);

        if (age < 18) {
            System.out.println("  You must be 18+ to rent a vehicle. Exiting.");
            System.exit(0);
        }

        boolean hasLicense = InputHelper.readYesNo(scanner, "Do you have a valid driving license?");
        if (!hasLicense) {
            System.out.println("  A driving license is required. Exiting.");
            System.exit(0);
        }

        System.out.print("Enter your contact number: ");
        String contact = InputHelper.readLine(scanner);

        User user = new User(name, age, hasLicense, contact);
        System.out.println("\n  Welcome to CityRide, " + name + "! [ID: " + user.getUserID() + "]");
        return user;
    }
}