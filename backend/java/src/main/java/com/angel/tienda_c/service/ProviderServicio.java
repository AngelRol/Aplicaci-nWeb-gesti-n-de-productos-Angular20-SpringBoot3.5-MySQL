package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Provider;

import java.util.List;

public interface ProviderServicio {
    //listar
    List<Provider> list();

    //Save
    Provider save(Provider customer);

    //Update
    Provider update(Integer id, Provider provider);

    //Delete
    Integer delete(Integer id);






}
