package payment;

public class UPIPayment extends PaymentStrategy {
    public boolean pay(String orderId, long amount) {
        // Implement UPI payment logic here
        // For simplicity, we will assume the payment is always successful
        System.out.println("UPI Payment of " + amount + " for order " + orderId + " was successful.");
        return true;
    }
}
