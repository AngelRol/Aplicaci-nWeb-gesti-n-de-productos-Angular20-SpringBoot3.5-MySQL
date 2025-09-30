package com.angel.tienda_c.controller;

import com.angel.tienda_c.model.Invoice;
import com.angel.tienda_c.service.InvoiceServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/invoice")
@CrossOrigin
public class InvoiceController {

    //Instanciamos el servicio
   @Autowired
    InvoiceServiceImpl serv;

    //Metodo listar get
    @GetMapping
    public ResponseEntity<List<Invoice>> list(){
        List<Invoice>data = serv.list();
        return ResponseEntity.ok(data);
    }

    //Metodo Guardar Post
    @PostMapping
    public ResponseEntity<Invoice> save(@RequestBody Invoice invoice){
        Invoice data = serv.save(invoice);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
//Metodo Actualizar PUT
    @PutMapping("/{id}")
    public ResponseEntity<Invoice> update(@PathVariable Integer id, @RequestBody Invoice invoice){
        Invoice result = serv.update(id, invoice);
        return ResponseEntity.ok(result);
    }

//Metodo Eliminar Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Integer id) {
        serv.delete(id);
        return ResponseEntity.noContent().build();
    }

}
