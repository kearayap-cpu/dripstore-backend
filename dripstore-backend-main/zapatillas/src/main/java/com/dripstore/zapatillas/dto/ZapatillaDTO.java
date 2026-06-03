package com.dripstore.zapatillas.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ZapatillaDTO {
    private Long idZapatilla;
    private String marca;
    private String modelo;
    private String talla;
    private BigDecimal precio;
    private Integer stock;
    private Boolean activo;
}