public class CreditCardTransaction extends Payment {

    private String cardNumber;
    private String nameOnCard;

    public CreditCardTransaction(int paymentID, double amount, PaymentStatus status,
                                 String cardNumber, String nameOnCard) {
        super(paymentID, amount, status);
        this.cardNumber = cardNumber;
        this.nameOnCard = nameOnCard;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getNameOnCard() {
        return nameOnCard;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setNameOnCard(String nameOnCard) {
        this.nameOnCard = nameOnCard;
    }

    @Override
    public boolean makeTransaction() {
        if (amount <= 0) {
            status = PaymentStatus.DECLINED;
            return false;
        }

        status = PaymentStatus.COMPLETED;
        return true;
    }

    @Override
    public String toString() {
        return "CreditCardTransaction{" +
            "paymentID=" + paymentID +
            ", amount=" + amount +
            ", status=" + status +
            ", cardNumber='" + cardNumber + '\'' +
            ", nameOnCard='" + nameOnCard + '\'' +
            '}';
    }
}
