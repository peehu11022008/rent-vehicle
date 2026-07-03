public class Payment {

    private static int counter = 9000;

    public enum PaymentMethod { CASH, CARD, UPI, NET_BANKING }
    public enum PaymentStatus { PENDING, SUCCESS, FAILED }

    private String paymentID;
    private double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

    public Payment(double amount, PaymentMethod method) {
        this.paymentID     = "PAY" + (++counter);
        this.amount        = amount;
        this.paymentMethod = method;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public boolean processPayment() {
        this.paymentStatus = PaymentStatus.SUCCESS;
        System.out.printf("%n  [OK] Payment of Rs.%.2f via %s successful! [%s]%n",
            amount, paymentMethod, paymentID);
        return true;
    }

    public void generateReceipt() {
        System.out.println("\n===== PAYMENT RECEIPT =====");
        System.out.println("Payment ID  : " + paymentID);
        System.out.printf("Amount Paid : Rs.%.2f%n", amount);
        System.out.println("Method      : " + paymentMethod);
        System.out.println("Status      : " + paymentStatus);
        System.out.println("===========================");
    }

    public PaymentStatus getStatus() { return paymentStatus; }
}