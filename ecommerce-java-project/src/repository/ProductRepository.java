package repository;

import java.util.HashMap;
import model.Product;

public class ProductRepository {
    HashMap<String, Product> map = new HashMap<>();

    public void addProduct(Product product) {
        map.put(product.getProductId(), product);
    }

    public boolean decrementStock(String productId, int qty) {

        Product p = map.get(productId);
        if (p.getStock() - qty >= 0) {
            p.setStock(p.getStock() - qty);
            return true;
        }
        return false;
    }

    public void incrementStock(String productId, int qty) {
        Product p = map.get(productId);
        p.setStock(p.getStock() + qty);
    }

    public Product getProductDetails(String productId) {
        return map.get(productId);
    }
}
