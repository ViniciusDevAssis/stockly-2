package com.viniciusdevassis.stockly_2.controllers;

import com.viniciusdevassis.stockly_2.entities.Product;
import com.viniciusdevassis.stockly_2.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    @GetMapping
    public List<Product> findAllProducts() {
        return service.findAllProducts();
    }

    @GetMapping("/{id}")
    public Product findProductById(@PathVariable Long id) {
        return service.findProductById(id);
    }

    @GetMapping("/name")
    public Product findProductByName(@RequestParam String name) {
        return service.findProductByName(name);
    }

    @PostMapping("/{userId}")
    public Product createProduct(@RequestBody Product product, @PathVariable Long userId) {
        return service.createProduct(product, userId);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@RequestBody Product product, @PathVariable Long id) {
        return service.updateProduct(product, id);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}
