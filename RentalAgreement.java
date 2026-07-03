public class RentalAgreement {

    private static int counter = 2000;

    private String agreementID;
    private boolean insuranceIncluded;

    private static final String[] TERMS = {
        "1. Renter must be 18+ years of age with a valid driving license.",
        "2. Insurance is NOT included unless explicitly purchased.",
        "3. Any damage to the vehicle will be charged to the renter.",
        "4. Vehicle must be returned with a full tank of fuel.",
        "5. Late returns attract a fine of Rs.500 per day.",
        "6. CityRide is not liable for personal belongings left in the vehicle.",
        "7. Traffic violations during rental period are the renter's responsibility."
    };

    public RentalAgreement(String rentalID) {
        this.agreementID       = "AGR" + (++counter);
        this.insuranceIncluded = false;
    }

    public void generateAgreement() {
        System.out.println("\n--- RENTAL AGREEMENT [" + agreementID + "] ---");
        displayClauses();
    }

    public void displayClauses() {
        System.out.println("\n--- Terms & Conditions [" + agreementID + "] ---");
        for (String term : TERMS) System.out.println("  " + term);
        System.out.println("  Insurance Included: " + (insuranceIncluded ? "Yes" : "No"));
        System.out.println("--------------------------------------------------");
    }

    public String getAgreementID() { return agreementID; }
}