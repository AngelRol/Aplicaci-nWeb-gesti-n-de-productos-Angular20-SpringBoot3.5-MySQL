package com.angel.tienda_c.controller;

import com.angel.tienda_c.model.Customer;

import com.angel.tienda_c.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/customer")
@CrossOrigin
public class CustomerController {

    //Instanciamos el servicio
   @Autowired
    CustomerServiceImpl serv;

    //Metodo listar get
    @GetMapping
    public ResponseEntity<List<Customer>> list(){
        List<Customer>data = serv.list();
        return ResponseEntity.ok(data);
    }

    //Metodo Guardar Post
    @PostMapping
    public ResponseEntity<Customer> save(@RequestBody Customer customer){
        Customer data = serv.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
//Metodo Actualizar PUT
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Integer id, @RequestBody Customer customer){
        Customer result = serv.update(id, customer);
        return ResponseEntity.ok(result);
    }

//Metodo Eliminar Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Integer id) {
        serv.delete(id);
        return ResponseEntity.noContent().build();
    }

}
