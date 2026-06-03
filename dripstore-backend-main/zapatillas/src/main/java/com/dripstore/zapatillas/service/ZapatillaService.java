package com.dripstore.zapatillas.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dripstore.zapatillas.dto.ZapatillaDTO;
import com.dripstore.zapatillas.model.Zapatilla;
import com.dripstore.zapatillas.repository.ZapatillaRepository;

@Service
public class ZapatillaService {

    @Autowired
    private ZapatillaRepository zapatillaRepository;

    // Obtener todo el catálogo mediante un bucle escolar clásico
    public List<ZapatillaDTO> obtenerTodas() {
        List<Zapatilla> entidades = zapatillaRepository.findAll();
        List<ZapatillaDTO> dtos = new ArrayList<>();

        // Mapeo manual imperativo prohibiendo el uso de streams o lambdas
        for (Zapatilla zapatilla : entidades) {
            ZapatillaDTO dto = new ZapatillaDTO();
            dto.setIdZapatilla(zapatilla.getIdZapatilla());
            dto.setMarca(zapatilla.getMarca());
            dto.setModelo(zapatilla.getModelo());
            dto.setTalla(zapatilla.getTalla());
            dto.setPrecio(zapatilla.getPrecio());
            dto.setStock(zapatilla.getStock());
            dto.setActivo(zapatilla.getActivo());
            
            dtos.add(dto);
        }
        return dtos;
    }

    // Buscar zapatilla por su ID primario
    public ZapatillaDTO obtenerPorId(Long id) {
        Optional<Zapatilla> optional = zapatillaRepository.findById(id);
        if (optional.isPresent()) {
            Zapatilla zapatilla = optional.get();
            ZapatillaDTO dto = new ZapatillaDTO();
            dto.setIdZapatilla(zapatilla.getIdZapatilla());
            dto.setMarca(zapatilla.getMarca());
            dto.setModelo(zapatilla.getModelo());
            dto.setTalla(zapatilla.getTalla());
            dto.setPrecio(zapatilla.getPrecio());
            dto.setStock(zapatilla.getStock());
            dto.setActivo(zapatilla.getActivo());
            return dto;
        }
        return null; // Retorno tradicional para manejo con condicionales if-else
    }

    // Insertar calzado en el catálogo
    public ZapatillaDTO registrarZapatilla(ZapatillaDTO dto) {
        Zapatilla zapatilla = new Zapatilla();
        zapatilla.setMarca(dto.getMarca());
        zapatilla.setModelo(dto.getModelo());
        zapatilla.setTalla(dto.getTalla());
        zapatilla.setPrecio(dto.getPrecio());
        zapatilla.setStock(dto.getStock());
        zapatilla.setActivo(dto.getActivo());

        Zapatilla guardada = zapatillaRepository.save(zapatilla);
        dto.setIdZapatilla(guardada.getIdZapatilla());
        return dto;
    }
}