public abstract class Payment {

    protected int paymentID;
    protected double amount;
    protected PaymentStatus status;

    public Payment(int paymentID, double amount, PaymentStatus status) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.status = status;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public abstract boolean makeTransaction();

    @Override
    public String toString() {
        return "Payment{" +
            "paymentID=" + paymentID +
            ", amount=" + amount +
            ", status=" + status +
            '}';
    }
}
