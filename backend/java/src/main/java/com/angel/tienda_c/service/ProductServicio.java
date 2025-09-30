package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Product;

import java.util.List;

public interface ProductServicio {
    //listar
    List<Product> list();

    //Save
    Product save(Product product);

    //Update
    Product update(Integer id, Product product);

    //Delete
    Integer delete(Integer id);
}
