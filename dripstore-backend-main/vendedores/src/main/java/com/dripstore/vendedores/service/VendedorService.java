package com.dripstore.vendedores.service;

import com.dripstore.vendedores.dto.VendedorDTO;
import com.dripstore.vendedores.model.Vendedor;
import com.dripstore.vendedores.repository.VendedorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VendedorService {

    private final VendedorRepository vendedorRepository;

    // Inyeccion por constructor tradicional para evitar problemas de acoplamiento
    public VendedorService(VendedorRepository vendedorRepository) {
        this.vendedorRepository = vendedorRepository;
    }

    // Recorrido de listas mediante bucle FOR academico (Sin expresiones lambdas complejas)
    public List<VendedorDTO> obtenerTodos() {
        List<Vendedor> vendedores = vendedorRepository.findAll();
        List<VendedorDTO> dtos = new ArrayList<>();
        
        for (Vendedor v : vendedores) {
            VendedorDTO dto = new VendedorDTO();
            dto.setIdVendedor(v.getIdVendedor());
            dto.setRut(v.getRut());
            dto.setNombres(v.getNombres());
            dto.setApellidos(v.getApellidos());
            dto.setCargo(v.getCargo());
            dto.setActivo(v.getActivo());
            dtos.add(dto);
        }
        return dtos;
    }

    public VendedorDTO obtenerPorId(Long id) {
        Optional<Vendedor> optional = vendedorRepository.findById(id);
        if (optional.isPresent()) {
            Vendedor v = optional.get();
            VendedorDTO dto = new VendedorDTO();
            dto.setIdVendedor(v.getIdVendedor());
            dto.setRut(v.getRut());
            dto.setNombres(v.getNombres());
            dto.setApellidos(v.getApellidos());
            dto.setCargo(v.getCargo());
            dto.setActivo(v.getActivo());
            return dto;
        }
        return null; // Retorno clasico nulo si el registro no existe
    }

    public VendedorDTO guardar(VendedorDTO dto) {
        Vendedor v = new Vendedor();
        v.setRut(dto.getRut());
        v.setNombres(dto.getNombres());
        v.setApellidos(dto.getApellidos());
        v.setCargo(dto.getCargo());
        v.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        Vendedor guardado = vendedorRepository.save(v);
        dto.setIdVendedor(guardado.getIdVendedor());
        return dto;
    }

    public VendedorDTO actualizar(Long id, VendedorDTO dto) {
        Optional<Vendedor> optional = vendedorRepository.findById(id);
        if (optional.isPresent()) {
            Vendedor v = optional.get();
            v.setRut(dto.getRut());
            v.setNombres(v.getNombres());
            v.setApellidos(dto.getApellidos());
            v.setCargo(dto.getCargo());
            v.setActivo(dto.getActivo());

            vendedorRepository.save(v);
            dto.setIdVendedor(v.getIdVendedor());
            return dto;
        }
        return null;
    }

    public boolean eliminar(Long id) {
        if (vendedorRepository.existsById(id)) {
            vendedorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}