package com.angel.tienda_c.controller;

import com.angel.tienda_c.model.Detail;
import com.angel.tienda_c.service.DetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/detail")
@CrossOrigin
public class DetailController {

    //Instanciamos el servicio
   @Autowired
    DetailServiceImpl serv;

    //Metodo listar get
    @GetMapping
    public ResponseEntity<List<Detail>> list(){
        List<Detail>data = serv.list();
        return ResponseEntity.ok(data);
    }

    //Metodo Guardar Post
    @PostMapping
    public ResponseEntity<List<Detail>> save(@RequestBody List<Detail> detail){
        List<Detail> data = serv.save(detail);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
    
//Metodo Actualizar PUT
    @PutMapping("/{id}")
    public ResponseEntity<Detail> update(@PathVariable Integer id, @RequestBody Detail detail){
        Detail result = serv.update(id, detail);
        return ResponseEntity.ok(result);
    }

//Metodo Eliminar Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Integer id) {
        serv.delete(id);
        return ResponseEntity.noContent().build();
    }

}
