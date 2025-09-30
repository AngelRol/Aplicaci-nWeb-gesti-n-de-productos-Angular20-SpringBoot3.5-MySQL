package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Invoice;

import java.util.List;

public interface InvoiceServicio {
    //listar
    List<Invoice> list();

    //Save
    Invoice save(Invoice invoice);

    //Update
    Invoice update(Integer id, Invoice invoice);

    //Delete
    Integer delete(Integer id);

}
