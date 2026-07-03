public class Inspection {

    private static int counter = 7000;

    private String inspectionID;
    private boolean isServiced;
    private boolean isCleaned;
    private String damageReport;

    public Inspection(boolean isServiced, boolean isCleaned, String damageReport) {
        this.inspectionID = "INS" + (++counter);
        this.isServiced   = isServiced;
        this.isCleaned    = isCleaned;
        this.damageReport = damageReport;
    }

    public void performInspection() {
        System.out.println("\n--- VEHICLE INSPECTION [" + inspectionID + "] ---");
        System.out.println("  Serviced : " + (isServiced ? "OK" : "Needs Service"));
        System.out.println("  Cleaned  : " + (isCleaned  ? "OK" : "Needs Cleaning"));
        System.out.println("  Damage   : " + (damageReport.isEmpty() ? "None" : damageReport));
        System.out.println("  Result   : " + (isPassed() ? "PASSED" : "FAILED"));
    }

    public void reportDamage(String damage) {
        this.damageReport = damage;
        System.out.println("  [!] Damage reported: " + damage);
    }

    public boolean isPassed() {
        return isServiced && isCleaned && damageReport.isEmpty();
    }
}