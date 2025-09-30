package com.angel.tienda_c.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "proveedor")
public class Provider {
//Declarar atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ide_prov;
    private String nom_prov;
    private String dir_prov;
    private String tel_prov;
    private String cor_prov;
}
