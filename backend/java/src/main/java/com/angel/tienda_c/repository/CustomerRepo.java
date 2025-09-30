package com.angel.tienda_c.repository;

import com.angel.tienda_c.model.Customer;
import  org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepo extends JpaRepository<Customer,Integer> {
}

