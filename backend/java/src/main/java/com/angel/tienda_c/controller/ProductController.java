package com.angel.tienda_c.controller;

import com.angel.tienda_c.model.Product;
import com.angel.tienda_c.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/product")
@CrossOrigin
public class ProductController {

    //Instanciamos el servicio
   @Autowired
    ProductServiceImpl serv;

    //Metodo listar get
    @GetMapping
    public ResponseEntity<List<Product>> list(){
        List<Product>data = serv.list();
        return ResponseEntity.ok(data);
    }

    //Metodo Guardar Post
    @PostMapping
    public ResponseEntity<Product> save(@RequestBody Product product){
        Product data = serv.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
//Metodo Actualizar PUT
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Integer id, @RequestBody Product product){
        Product result = serv.update(id, product);
        return ResponseEntity.ok(result);
    }

//Metodo Eliminar Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Integer id) {
        serv.delete(id);
        return ResponseEntity.noContent().build();
    }

}
