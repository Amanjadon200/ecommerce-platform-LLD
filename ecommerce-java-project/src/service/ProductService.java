package service;

import repository.ProductRepository;
import model.Product;

public class ProductService {
    private ProductRepository productRepository;

    ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(String productId, String name, int price, int stock) {
        productRepository.addProduct(new Product(productId, stock, price));
    }

    public Product getProductDetails(String productId) {
        return productRepository.getProductDetails(productId);
    }

    public void releaseStock(String productId, int qty) {
        productRepository.incrementStock(productId, qty);
    }

    public void reserveStock(String productId, int qty) {
        productRepository.decrementStock(productId, qty);
    }
}
