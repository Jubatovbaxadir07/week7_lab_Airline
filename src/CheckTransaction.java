public class CheckTransaction extends Payment {

    private String bankName;
    private String checkNumber;

    public CheckTransaction(int paymentID, double amount, PaymentStatus status,
                            String bankName, String checkNumber) {
        super(paymentID, amount, status);
        this.bankName = bankName;
        this.checkNumber = checkNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public String getCheckNumber() {
        return checkNumber;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setCheckNumber(String checkNumber) {
        this.checkNumber = checkNumber;
    }

    @Override
    public boolean makeTransaction() {
        if (amount <= 0 || checkNumber == null || checkNumber.isEmpty()) {
            status = PaymentStatus.DECLINED;
            return false;
        }

        status = PaymentStatus.COMPLETED;
        return true;
    }

    @Override
    public String toString() {
        return "CheckTransaction{" +
            "paymentID=" + paymentID +
            ", amount=" + amount +
            ", status=" + status +
            ", bankName='" + bankName + '\'' +
            ", checkNumber='" + checkNumber + '\'' +
            '}';
    }
}
