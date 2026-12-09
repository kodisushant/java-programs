public class Payment {
    private static int nextPaymentId = 9001;

    private int paymentId;
    private double amount;
    private String paymentMode;
    private PaymentStatus paymentStatus;
    private Ride ride;

    public Payment(Ride ride, double amount, String paymentMode) {
        this.paymentId = nextPaymentId++;
        this.ride = ride;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentStatus = PaymentStatus.PENDING;
        ride.attachPayment(this);
    }

    public boolean makePayment(double amount, String mode) {
        if (amount != this.amount) {
            System.out.println("Payment amount mismatch for ride " + ride.getRideId());
            return false;
        }
        this.paymentMode = mode;
        this.paymentStatus = PaymentStatus.PAID;
        System.out.println("Payment of Rs." + amount + " via " + mode + " successful for ride " + ride.getRideId());
        return true;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public Ride getRide() {
        return ride;
    }
}
