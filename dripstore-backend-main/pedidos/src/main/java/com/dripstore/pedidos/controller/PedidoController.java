package com.dripstore.pedidos.controller;

import com.dripstore.pedidos.dto.PedidoRequestDTO;
import com.dripstore.pedidos.dto.PedidoResponseDTO;
import com.dripstore.pedidos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> crearPedido(@RequestBody PedidoRequestDTO request) {
        PedidoResponseDTO resultado = pedidoService.registrarPedido(request);
        if (resultado != null) {
            return ResponseEntity.ok(resultado);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        PedidoResponseDTO resultado = pedidoService.obtenerPorId(id);
        if (resultado != null) {
            return ResponseEntity.ok(resultado);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/cliente-rut/{rut}")
    public ResponseEntity<List<PedidoResponseDTO>> buscarPorRutCliente(@PathVariable String rut) {
        return ResponseEntity.ok(pedidoService.buscarPedidosPorRutCliente(rut));
    }
}