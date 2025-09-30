package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Invoice;
import com.angel.tienda_c.repository.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceServicio {
//Instanciar el repositorio

    @Autowired
    private InvoiceRepo repo;

    @Override
    public List<Invoice> list() {
        return repo.findAll();
    }

    @Override
    public Invoice save(Invoice invoice) {
       return repo.save(invoice);
        }

@Override
public Invoice update(Integer id, Invoice invoice) {
        invoice.setNum_fact(id);
        return repo.save(invoice);
}

    @Override
    public Integer delete(Integer id) {
        repo.deleteById(id);
        return id;
    }
}






