package com.dripstore.zapatillas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dripstore.zapatillas.dto.ZapatillaDTO;
import com.dripstore.zapatillas.service.ZapatillaService;

@RestController
@RequestMapping("/api/zapatillas")
public class ZapatillaController {

    @Autowired
    private ZapatillaService zapatillaService;

    @GetMapping
    public ResponseEntity<List<ZapatillaDTO>> listarZapatillas() {
        return ResponseEntity.ok(zapatillaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZapatillaDTO> buscarPorId(@PathVariable Long id) {
        ZapatillaDTO dto = zapatillaService.obtenerPorId(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ZapatillaDTO> crearZapatilla(@RequestBody ZapatillaDTO dto) {
        return ResponseEntity.ok(zapatillaService.registrarZapatilla(dto));
    }
}