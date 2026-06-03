package com.dripstore.clientes.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entidad que representa la tabla 'cliente' en la base de datos dripstore_clientes.
 */
@Data
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    private String rut;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;
    private Boolean activo;
}