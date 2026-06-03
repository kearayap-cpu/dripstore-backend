package com.dripstore.pedidos.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PedidoResponseDTO {
    private Long idPedido;
    private Long idCliente;
    private Long idVendedor;
    private LocalDateTime fechaHora;
    private String estado;
    private BigDecimal totalGeneral;
    private List<DetallePedidoDTO> detalles;
}