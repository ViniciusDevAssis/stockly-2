package com.viniciusdevassis.stockly_2.repositories;

import com.viniciusdevassis.stockly_2.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findProductByName(String name);
}
