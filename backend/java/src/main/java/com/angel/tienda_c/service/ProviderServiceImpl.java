package com.angel.tienda_c.service;


import com.angel.tienda_c.model.Provider;
import com.angel.tienda_c.repository.ProviderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderServiceImpl implements ProviderServicio {
//Instanciar el repositorio

    @Autowired
    private ProviderRepo repo;

    @Override
    public List<Provider> list() {
        return repo.findAll();
    }

    @Override
    public Provider save(Provider provider) {
       return repo.save(provider);
        }

@Override
public Provider update(Integer id, Provider provider) {
        provider.setIde_prov(id);
        return  repo.save(provider);
}

    @Override
    public Integer delete(Integer id) {
        repo.deleteById(id);
        return id;
    }
}
