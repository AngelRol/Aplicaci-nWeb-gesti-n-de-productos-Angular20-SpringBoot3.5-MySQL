package com.angel.tienda_c.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto")
public class Product {
    //Declarar atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ide_prod;
    private String nom_prod;
    private int pre_prod;
    private int can_prod;
    private String img_prod;

    @ManyToOne
    @JoinColumn(name = "prv_prod", referencedColumnName = "ide_prov")
    private Provider provider;
}

