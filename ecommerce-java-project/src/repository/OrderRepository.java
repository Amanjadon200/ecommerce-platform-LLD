package repository;

import model.Order;
import java.util.HashMap;

public class OrderRepository {
    HashMap<String, Order> hm = new HashMap<>();

    public void createOrder(Order order) {
        hm.put(order.getOrderId(), order);
    }

    public Order getOrder(String orderId) {
        return hm.get(orderId);
    }
    public void updatePaymentStatus(String orderId, String paymentStatus) {
        Order order = hm.get(orderId);
        if (order != null) {
            order.setPaymentStatus(paymentStatus);
        }
    }
}
