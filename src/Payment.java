class Payment {
    private final int bookingId;
    private final double amount;
    private PaymentStatus status;

    public Payment(int bookingId, double amount) {
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public void processPayment() {
        this.status = PaymentStatus.SUCCESS;
        System.out.println("Payment of ₹" + amount + " was successful!");
    }

    public PaymentStatus getStatus() { return status; }
}
