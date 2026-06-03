package com.dripstore.facturas.controller;

import com.dripstore.facturas.dto.FacturaDTO;
import com.dripstore.facturas.dto.ReporteIngresosDTO;
import com.dripstore.facturas.service.FacturaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public ResponseEntity<List<FacturaDTO>> listarTodas() {
        return ResponseEntity.ok(facturaService.obtenerTodas());
    }

    @PostMapping
    public ResponseEntity<FacturaDTO> crear(@RequestBody FacturaDTO dto) {
        return ResponseEntity.ok(facturaService.emitirFactura(dto));
    }

    // Endpoint del Reporte por rango de fechas pedido en la rúbrica
    @GetMapping("/reporte")
    public ResponseEntity<ReporteIngresosDTO> obtenerReporte(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        
        return ResponseEntity.ok(facturaService.generarReporteFinanciero(inicio, fin));
    }
}