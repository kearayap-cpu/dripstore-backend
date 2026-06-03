package com.dripstore.facturas.repository;

import com.dripstore.facturas.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface FacturaRepository extends JpaRepository<Factura, Long> {

    @Query(value = "SELECT COUNT(*) FROM factura WHERE fecha_emision BETWEEN :inicio AND :fin", nativeQuery = true)
    Long contarFacturasEnRango(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

    @Query(value = "SELECT COALESCE(SUM(monto_total), 0) FROM factura WHERE fecha_emision BETWEEN :inicio AND :fin", nativeQuery = true)
    BigDecimal sumarIngresosEnRango(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
}