package com.dripstore.zapatillas.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "zapatilla")
public class Zapatilla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zapatilla")
    private Long idZapatilla;

    private String marca;
    private String modelo;
    private String talla;
    private BigDecimal precio;
    private Integer stock;
    private Boolean activo;
}