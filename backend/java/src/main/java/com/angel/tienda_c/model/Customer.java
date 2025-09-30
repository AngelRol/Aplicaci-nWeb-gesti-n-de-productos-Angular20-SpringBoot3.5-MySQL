package com.angel.tienda_c.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cliente")
public class Customer {
//Declarar atributos
    @Id

    private int ide_clie;
    private String nom_clie;
    private String dir_clie;
    private String tel_clie;
    private String cor_clie;
    private String gen_clie;
    private String fna_clie;
}
