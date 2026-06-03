package com.dripstore.vendedores.dto;

import lombok.Data;
@Data
public class VendedorDTO {
    private Long idVendedor;
    private String rut;
    private String nombres;
    private String apellidos;
    private String cargo;
    private Boolean activo;
}