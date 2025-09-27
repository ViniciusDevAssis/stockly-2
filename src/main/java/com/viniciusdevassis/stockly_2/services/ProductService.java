package com.viniciusdevassis.stockly_2.services;

import com.viniciusdevassis.stockly_2.entities.Product;
import com.viniciusdevassis.stockly_2.entities.User;
import com.viniciusdevassis.stockly_2.enums.Status;
import com.viniciusdevassis.stockly_2.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {
    
    private final ProductRepository repository;
    private final UserService userService;

    @Transactional
    public Product createProduct(Product product, Long userId) {
        User user = userService.findUserById(userId);
        product.setStatus(Status.ACTIVE);
        product.setUser(user);
        product.setCreatedAt(LocalDateTime.now());
        return repository.save(product);
    }
    
    public Product findProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Product> findAllProducts() {
        return repository.findAll();
    }

    @Transactional
    public Product updateProduct(Product obj, Long id) {
        Product product = findProductById(id);
        
        product.setName(
                obj.getName() != null && !obj.getName().isBlank()
                ? obj.getName() : product.getName()
        );
        product.setCategory(
                obj.getCategory() != null && !obj.getCategory().isBlank()
                ? obj.getCategory() : product.getCategory()
        );
        product.setQuantity(
                obj.getQuantity() != null ? obj.getQuantity() : product.getQuantity()
        );
        product.setPrice(
                obj.getPrice() != null && obj.getPrice() > 0
                ? obj.getPrice() : product.getPrice()
        );

        product.setUpdatedAt(LocalDateTime.now());
        repository.save(product);
        return product;
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public Product findProductByName(String name) {
        return repository.findProductByName(name);
    }
}
