import java.util.ArrayList;
import java.util.List;

public class User {

    private static int counter = 1000;

    private String userID;
    private String name;
    private int age;
    private boolean hasLicense;
    private String contactNumber;
    private List<Rental> rentalHistory;

    public User(String name, int age, boolean hasLicense, String contactNumber) {
        this.userID        = "USR" + (++counter);
        this.name          = name;
        this.age           = age;
        this.hasLicense    = hasLicense;
        this.contactNumber = contactNumber;
        this.rentalHistory = new ArrayList<>();
    }

    public void addRental(Rental rental)           { rentalHistory.add(rental); }
    public String getUserID()                      { return userID; }
    public String getName()                        { return name; }
    public int getAge()                            { return age; }
    public boolean hasLicense()                    { return hasLicense; }
    public String getContactNumber()               { return contactNumber; }
    public List<Rental> getRentalHistory()         { return rentalHistory; }
}