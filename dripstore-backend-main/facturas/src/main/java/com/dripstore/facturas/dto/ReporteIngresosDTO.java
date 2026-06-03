package com.dripstore.facturas.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ReporteIngresosDTO {
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Long totalFacturasEmitidas;
    private BigDecimal totalIngresosCalculados;
}