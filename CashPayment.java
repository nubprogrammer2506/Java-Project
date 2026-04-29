// Implementation of PaymentMethod
public class CashPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        // Simulate cash payment processing
        System.out.println("Processing cash payment of ₹" + amount);
        return true; // Cash payment always succeeds in this simulation
    }

    @Override
    public String getPaymentType() {
        return "Cash";
    }

    @Override
    public double getTransactionFee() {
        return 0.0; // No fee for cash
    }
}