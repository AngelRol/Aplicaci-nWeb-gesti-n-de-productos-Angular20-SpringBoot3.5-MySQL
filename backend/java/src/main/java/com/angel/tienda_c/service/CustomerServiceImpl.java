package com.angel.tienda_c.service;


import com.angel.tienda_c.model.Customer;
import com.angel.tienda_c.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerServicio {

    //Instanciar el repositorio
    @Autowired
    private CustomerRepo repo;

    @Override
    public List<Customer> list() {
        return repo.findAll();
    }

    @Override
    public Customer save(Customer customer) {
       return repo.save(customer);
        }

@Override
public Customer update(Integer id, Customer customer) {
        customer.setIde_clie(id);
        return  repo.save(customer);
}

    @Override
    public Integer delete(Integer id) {
        return 0;
    }


}
