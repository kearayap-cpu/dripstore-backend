package com.dripstore.pedidos.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DetallePedidoDTO {
    private Long idZapatilla;
    private Integer cantidad;
    private BigDecimal precioUnitario;
}