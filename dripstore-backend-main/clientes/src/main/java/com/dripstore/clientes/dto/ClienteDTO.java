package com.dripstore.clientes.dto;

import lombok.Data;

/**
 * Objeto usado para transferir los datos entre el controlador y el servicio
 * sin exponer directamente la entidad de la base de datos.
 */
@Data
public class ClienteDTO {
    private Long idCliente;
    private String rut;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;
    private Boolean activo;
}