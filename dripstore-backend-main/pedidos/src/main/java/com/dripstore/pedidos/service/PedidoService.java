package com.dripstore.pedidos.service;

import com.dripstore.pedidos.client.ClienteClient;
import com.dripstore.pedidos.client.VendedorClient;
import com.dripstore.pedidos.dto.DetallePedidoDTO;
import com.dripstore.pedidos.dto.PedidoRequestDTO;
import com.dripstore.pedidos.dto.PedidoResponseDTO;
import com.dripstore.pedidos.model.DetallePedido;
import com.dripstore.pedidos.model.Pedido;
import com.dripstore.pedidos.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    private final PedidoRepository pedidoRepository;
    private final ClienteClient clienteClient;
    private final VendedorClient vendedorClient;

    public PedidoService(PedidoRepository pedidoRepository, ClienteClient clienteClient, VendedorClient vendedorClient) {
        this.pedidoRepository = pedidoRepository;
        this.clienteClient = clienteClient;
        this.vendedorClient = vendedorClient;
    }

    public PedidoResponseDTO registrarPedido(PedidoRequestDTO request) {
        log.info("Iniciando validacion remota para registrar el pedido...");

        try {
            ResponseEntity<Object> resCliente = clienteClient.buscarPorId(request.getIdCliente());
            if (!resCliente.getStatusCode().is2xxSuccessful()) {
                log.warn("El cliente {} no existe.", request.getIdCliente());
                return null;
            }
        } catch (Exception e) {
            log.error("Error al conectar con servicio clientes: {}", e.getMessage());
            return null;
        }

        try {
            ResponseEntity<Object> resVendedor = vendedorClient.buscarPorId(request.getIdVendedor());
            if (!resVendedor.getStatusCode().is2xxSuccessful()) {
                log.warn("El vendedor {} no existe.", request.getIdVendedor());
                return null;
            }
        } catch (Exception e) {
            log.error("Error al conectar con servicio vendedores: {}", e.getMessage());
            return null;
        }

        Pedido pedido = new Pedido();
        pedido.setIdCliente(request.getIdCliente());
        pedido.setIdVendedor(request.getIdVendedor());
        pedido.setFechaHora(LocalDateTime.now());
        pedido.setEstado("PENDING");
        
        List<DetallePedido> detallesEntidad = new ArrayList<>();
        BigDecimal totalAcumulado = BigDecimal.ZERO;

        for (DetallePedidoDTO dDto : request.getDetalles()) {
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setIdZapatilla(dDto.getIdZapatilla());
            detalle.setCantidad(dDto.getCantidad());
            detalle.setPrecioUnitario(dDto.getPrecioUnitario());

            BigDecimal subtotal = dDto.getPrecioUnitario().multiply(new BigDecimal(dDto.getCantidad()));
            detalle.setSubtotalLinea(subtotal);
            
            totalAcumulado = totalAcumulado.add(subtotal);
            detallesEntidad.add(detalle);
        }

        pedido.setTotalGeneral(totalAcumulado);
        pedido.setDetalles(detallesEntidad);

        Pedido guardado = pedidoRepository.save(pedido);
        log.info("Pedido guardado con exito. ID: {}", guardado.getIdPedido());

        return mapearAResponse(guardado);
    }

    public List<PedidoResponseDTO> buscarPedidosPorRutCliente(String rut) {
        log.info("Consultando pedidos asociados al RUT cliente: {}", rut);
        List<PedidoResponseDTO> respuesta = new ArrayList<>();

        try {
            ResponseEntity<Object> response = clienteClient.buscarPorRut(rut);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                LinkedHashMap<String, Object> clienteMap = (LinkedHashMap<String, Object>) response.getBody();
                Long idCliente = Long.valueOf(clienteMap.get("idCliente").toString());

                List<Pedido> pedidos = pedidoRepository.findByIdCliente(idCliente);
                for (Pedido p : pedidos) {
                    respuesta.add(mapearAResponse(p));
                }
            }
        } catch (Exception e) {
            log.error("Error en busqueda cruzada por RUT: {}", e.getMessage());
        }

        return respuesta;
    }

    public PedidoResponseDTO obtenerPorId(Long id) {
        Optional<Pedido> optional = pedidoRepository.findById(id);
        if (optional.isPresent()) {
            return mapearAResponse(optional.get());
        }
        return null;
    }

    private PedidoResponseDTO mapearAResponse(Pedido p) {
        PedidoResponseDTO res = new PedidoResponseDTO();
        res.setIdPedido(p.getIdPedido());
        res.setIdCliente(p.getIdCliente());
        res.setIdVendedor(p.getIdVendedor());
        res.setFechaHora(p.getFechaHora());
        res.setEstado(p.getEstado());
        res.setTotalGeneral(p.getTotalGeneral());

        List<DetallePedidoDTO> detallesDto = new ArrayList<>();
        if (p.getDetalles() != null) {
            for (DetallePedido d : p.getDetalles()) {
                DetallePedidoDTO dDto = new DetallePedidoDTO();
                dDto.setIdZapatilla(d.getIdZapatilla());
                dDto.setCantidad(d.getCantidad());
                dDto.setPrecioUnitario(d.getPrecioUnitario());
                dDto.setSubtotalLinea(d.getSubtotalLinea());
                detallesDto.add(dDto);
            }
        }
        res.setDetalles(detallesDto);
        return res;
    }
}