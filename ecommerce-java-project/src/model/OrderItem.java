package model;

public class OrderItem {
    String productId;
    int quantity;
    int price;

    public OrderItem(String productId, int quantity, int price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }
}