package com.inventory.system.service;

import com.inventory.system.model.Product;
import com.inventory.system.model.Transaction;
import com.inventory.system.repository.ProductRepository;
import com.inventory.system.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(query, query);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }

    @Transactional
    public void updateStock(Long productId, Integer change, String type) {
        Product product = getProductById(productId);
        if (product != null) {
            product.setQuantity(product.getQuantity() + change);
            productRepository.save(product);

            Transaction transaction = new Transaction();
            transaction.setProduct(product);
            transaction.setQuantityChange(change);
            transaction.setType(type);
            transaction.setTimestamp(LocalDateTime.now());
            transaction.setTotalPrice(Math.abs(change) * product.getPrice());
            transactionRepository.save(transaction);
        }
    }
}
