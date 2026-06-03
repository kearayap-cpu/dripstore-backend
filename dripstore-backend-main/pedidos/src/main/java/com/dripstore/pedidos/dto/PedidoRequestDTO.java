package com.dripstore.pedidos.dto;

import java.util.List;

import lombok.Data;

@Data
public class PedidoRequestDTO {
    private Long idCliente;
    private Long idVendedor;
    private List<DetallePedidoDTO> detalles;
}