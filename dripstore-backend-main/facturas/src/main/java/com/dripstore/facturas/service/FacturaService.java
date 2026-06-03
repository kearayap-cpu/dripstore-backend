package com.dripstore.facturas.service;

import com.dripstore.facturas.dto.FacturaDTO;
import com.dripstore.facturas.dto.ReporteIngresosDTO;
import com.dripstore.facturas.model.Factura;
import com.dripstore.facturas.repository.FacturaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FacturaService {

    private final FacturaRepository facturaRepository;

    public FacturaService(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    public List<FacturaDTO> obtenerTodas() {
        List<Factura> facturas = facturaRepository.findAll();
        List<FacturaDTO> dtos = new ArrayList<>();
        for (Factura f : facturas) {
            FacturaDTO dto = new FacturaDTO();
            dto.setIdFactura(f.getIdFactura());
            dto.setIdPedido(f.getIdPedido());
            dto.setNumeroFactura(f.getNumeroFactura());
            dto.setFechaEmision(f.getFechaEmision());
            dto.setMontoTotal(f.getMontoTotal());
            dto.setMetodoPago(f.getMetodoPago());
            dtos.add(dto);
        }
        return dtos;
    }

    public FacturaDTO emitirFactura(FacturaDTO dto) {
        Factura f = new Factura();
        f.setIdPedido(dto.getIdPedido());
        // Genera un folio único alfa-numérico para simular una factura real
        f.setNumeroFactura("FAC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        f.setFechaEmision(LocalDateTime.now());
        f.setMontoTotal(dto.getMontoTotal());
        f.setMetodoPago(dto.getMetodoPago() != null ? dto.getMetodoPago() : "EFECTIVO");

        Factura guardada = facturaRepository.save(f);
        dto.setIdFactura(guardada.getIdFactura());
        dto.setNumeroFactura(guardada.getNumeroFactura());
        dto.setFechaEmision(guardada.getFechaEmision());
        return dto;
    }

    public ReporteIngresosDTO generarReporteFinanciero(LocalDateTime inicio, LocalDateTime fin) {
        Long conteo = facturaRepository.contarFacturasEnRango(inicio, fin);
        BigDecimal ingresos = facturaRepository.sumarIngresosEnRango(inicio, fin);

        ReporteIngresosDTO reporte = new ReporteIngresosDTO();
        reporte.setFechaInicio(inicio);
        reporte.setFechaFin(fin);
        reporte.setTotalFacturasEmitidas(conteo);
        reporte.setTotalIngresosCalculados(ingresos);

        return reporte;
    }
}