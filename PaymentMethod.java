// Interface for payment methods
public interface PaymentMethod {
    boolean processPayment(double amount);
    String getPaymentType();
    double getTransactionFee();
}