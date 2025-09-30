package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Detail;

import java.util.List;

public interface DetailServicio {
    //listar
    List<Detail> list();

    //Save
    List<Detail> save(List<Detail> detail);

    //Update
    Detail update(Integer id, Detail detail);

    //Delete
    Integer delete(Integer id);
}
