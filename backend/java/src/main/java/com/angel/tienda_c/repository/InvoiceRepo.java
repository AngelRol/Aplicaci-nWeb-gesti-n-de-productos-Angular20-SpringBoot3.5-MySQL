package com.angel.tienda_c.repository;

import com.angel.tienda_c.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InvoiceRepo extends JpaRepository<Invoice,Integer> {
}

