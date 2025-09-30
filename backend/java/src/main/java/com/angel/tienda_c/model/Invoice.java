package com.angel.tienda_c.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "factura")
public class Invoice {
    //Declarar atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int num_fact;
    private String fec_fact;
    private String obs_fact;
    private int tot_fact;
    
    @ManyToOne
    @JoinColumn(name = "cli_fact", referencedColumnName = "ide_clie")
    private Customer customer;
}

