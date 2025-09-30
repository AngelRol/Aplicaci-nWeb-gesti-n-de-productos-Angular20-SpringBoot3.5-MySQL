package com.angel.tienda_c.service;

import com.angel.tienda_c.model.Detail;
import com.angel.tienda_c.repository.DetailRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailServiceImpl implements DetailServicio {
//Instanciar el repositorio

    @Autowired
    private DetailRepo repo;

    @Override
    public List<Detail> list() {
        return repo.findAll();
    }

    @Override
    public List<Detail> save(List<Detail> detail) {
       return repo.saveAll(detail);
        }

@Override
public Detail update(Integer id, Detail detail) {
        detail.setIde_deta(id);
        return repo.save(detail);
}

    @Override
    public Integer delete(Integer id) {
        repo.deleteById(id);
        return id;
    }
}






