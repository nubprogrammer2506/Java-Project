// Implementation of PaymentMethod
public class CardPayment implements PaymentMethod {
    private String cardNumber;
    private String cardHolderName;
    private double lastTransactionAmount; // Store last amount for fee calculation

    public CardPayment(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public boolean processPayment(double amount) {
        // Simulate card payment processing
        if (cardNumber == null || cardNumber.isEmpty()) {
            System.out.println("Invalid card details");
            return false;
        }
        this.lastTransactionAmount = amount;
        System.out.println("Processing card payment of ₹" + amount + " for " + cardHolderName);
        return true; // Assume success for demo
    }

    @Override
    public String getPaymentType() {
        return "Card";
    }

    @Override
    public double getTransactionFee() {
        return lastTransactionAmount * 0.02; // 2% transaction fee
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }
}