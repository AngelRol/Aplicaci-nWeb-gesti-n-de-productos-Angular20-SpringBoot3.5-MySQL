package com.angel.tienda_c.controller;

import com.angel.tienda_c.model.Provider;
import com.angel.tienda_c.service.ProviderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/provider")
@CrossOrigin
public class ProviderController {

    //Instanciamos el servicio
   @Autowired
    ProviderServiceImpl serv;

    //Metodo listar get
    @GetMapping
    public ResponseEntity<List<Provider>> list(){
        List<Provider>data = serv.list();
        return ResponseEntity.ok(data);
    }

    //Metodo Guardar Post
    @PostMapping
    public ResponseEntity<Provider> save(@RequestBody Provider provider){
        Provider data = serv.save(provider);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
//Metodo Actualizar PUT
    @PutMapping("/{id}")
    public ResponseEntity<Provider> update(@PathVariable Integer id, @RequestBody Provider provider){
        Provider result = serv.update(id, provider);
        return ResponseEntity.ok(result);
    }

//Metodo Eliminar Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Integer id) {
        serv.delete(id);
        return ResponseEntity.noContent().build();
    }

}
