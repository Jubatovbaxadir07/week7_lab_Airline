public class CashTransaction extends Payment {

    private double cashTendered;

    public CashTransaction(int paymentID, double amount, PaymentStatus status, double cashTendered) {
        super(paymentID, amount, status);
        this.cashTendered = cashTendered;
    }

    public double getCashTendered() {
        return cashTendered;
    }

    public void setCashTendered(double cashTendered) {
        this.cashTendered = cashTendered;
    }


    @Override
    public boolean makeTransaction() {
        if (amount <= 0 || cashTendered < amount) {
            status = PaymentStatus.DECLINED;
            return false;
        }

        status = PaymentStatus.COMPLETED;
        return true;
    }

    @Override
    public String toString() {
        return "CashTransaction{" +
            "paymentID=" + paymentID +
            ", amount=" + amount +
            ", status=" + status +
            ", cashTendered=" + cashTendered +
            '}';
    }
}
