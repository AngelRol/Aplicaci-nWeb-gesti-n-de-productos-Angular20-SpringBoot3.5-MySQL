package com.angel.tienda_c.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "detalle")
public class Detail {
    //Declarar atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ide_deta;
    private int fac_deta;
    private int pro_deta;
    private int can_deta;
    private int val_deta;
}

