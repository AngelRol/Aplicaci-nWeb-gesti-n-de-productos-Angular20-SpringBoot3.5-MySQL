package com.angel.tienda_c.repository;

import com.angel.tienda_c.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepo extends JpaRepository<Product,Integer> {
}

