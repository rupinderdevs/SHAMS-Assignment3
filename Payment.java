public class Payment {
    private String id;
    private double amount;
    private PaymentStatus status;

    public Payment(String id, double amount) {
        this.id = id;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public boolean process() {
        // Simulate
        System.out.println("Processing payment ID: " + id + " for amount: " + amount);
        status = PaymentStatus.COMPLETED;
        return true;
    }

    public void refund() {
        if (status == PaymentStatus.COMPLETED) {
            System.out.println("Refunding payment ID: " + id);
            status = PaymentStatus.REFUNDED;
        }
    }

    // Getters
    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}