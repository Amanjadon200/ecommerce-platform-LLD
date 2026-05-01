package model;

import java.util.List;

public class Order {
    List<OrderItem> items;
    String userId;
    String orderId;
    int totalAmount;
    String status;

    public Order(String orderId, String userId, List<OrderItem> items, String status) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = items;
        this.totalAmount = items.stream().mapToInt(i -> i.price * i.quantity).sum();
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.status = paymentStatus;
    }
    public String getPaymentStatus() {
        return status;
    }
}
