package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Customer;

import java.util.List;

public interface CustomerServicio {
    //listar
    List<Customer> list();

    //Save
    Customer save(Customer customer);

    //Update
    Customer update(Integer id, Customer customer);

    //Delete
    Integer delete(Integer id);

}
