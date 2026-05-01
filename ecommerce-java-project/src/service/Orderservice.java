package service;

import java.util.List;
import repository.OrderRepository;
import repository.ProductRepository;
import model.Order;
import model.Product;
import model.OrderItem;

public class Orderservice {
    private OrderRepository orderRepository;
    private ProductRepository productRepository;

    Orderservice(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public Order createOrder(String userId, List<OrderItem> items) {

        // validate order
        if (userId == null || items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Invalid order details");
        }
        // check inventory
        for (OrderItem item : items) {
            // Assuming item is a Product object with an ID and quantity
            String productId = item.getProductId();
            int requestedQuantity = item.getQuantity();
            Product product = productRepository.getProductDetails(productId);
            if (product == null || product.getStock() < requestedQuantity) {
                throw new IllegalArgumentException("Insufficient inventory for product: " + productId);
            }
        }
        // reserve stock
        for (OrderItem item : items) {
            String productId = item.getProductId();
            int requestedQuantity = item.getQuantity();
            productRepository.decrementStock(productId, requestedQuantity);
        }
        orderRepository.createOrder(new Order("orderId", userId, items, "CREATED"));
        return orderRepository.getOrder("orderId");
    }

}