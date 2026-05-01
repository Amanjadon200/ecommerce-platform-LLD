package payment;

public class CreditCardPayment extends PaymentStrategy {
    public boolean pay(String orderId, long amount) {
        // Implement credit card payment logic here
        // For simplicity, we will assume the payment is always successful
        System.out.println("Credit Card Payment of " + amount + " for order " + orderId + " was successful.");
        return true;
    }
}
