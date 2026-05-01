package service;
import payment.PaymentStrategy;
import payment.CreditCardPayment;
import payment.UPIPayment;
import repository.OrderRepository;
import model.Order;
public class PaymentService {
    private OrderRepository orderRepository;
    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public boolean processPayment(String orderId, long amount, String paymentMethod) {
        PaymentStrategy paymentStrategy;
        if (paymentMethod.equals("CREDIT_CARD")) {
            paymentStrategy = new CreditCardPayment();
        } else if (paymentMethod.equals("UPI")) {
            paymentStrategy = new UPIPayment();
        } else {
            throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }
        boolean isPaymentSuccessful = paymentStrategy.pay(orderId, amount);
        // Update order payment status based on payment result
        orderRepository.updatePaymentStatus(orderId, isPaymentSuccessful ? "PAID" : "FAILED");
        return isPaymentSuccessful;
    }
    public void webhook(String orderId, String paymentStatus) {
        // Handle payment status updates from payment gateway
        // idempotency can be handled here by checking the current payment status of the order before updating
        Order order = orderRepository.getOrder(orderId);
        if (order != null && !order.getPaymentStatus().equals(paymentStatus)) {
            orderRepository.updatePaymentStatus(orderId, paymentStatus);
        }
    }
}
