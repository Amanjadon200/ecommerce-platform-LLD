package model;

public class Product {
    String productId;
    int stock;
    long price;

    public Product(String productId, int stock, long price) {
        this.productId = productId;
        this.stock = stock;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public long getPrice() {
        return price;
    }

    public String getId() {
        return productId;
    }
}