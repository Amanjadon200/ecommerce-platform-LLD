package payment;

public class PaymentStrategy {
    public boolean pay(String orderId, long amount) {
        // Implement payment logic here
        // For simplicity, we will assume the payment is always successful
        System.out.println("Payment of " + amount + " for order " + orderId + " was successful.");
        return true;
    }
}
