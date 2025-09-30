package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Product;
import com.angel.tienda_c.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductServicio {
//Instanciar el repositorio

    @Autowired
    private ProductRepo repo;

    @Override
    public List<Product> list() {
        return repo.findAll();
    }

    @Override
    public Product save(Product product) {
       return repo.save(product);
        }

@Override
public Product update(Integer id, Product product) {
        product.setIde_prod(id);
        return repo.save(product);
}

    @Override
    public Integer delete(Integer id) {
        repo.deleteById(id);
        return id;
    }
}






