package com.dripstore.clientes.service;

import com.dripstore.clientes.dto.ClienteDTO;
import com.dripstore.clientes.model.Cliente;
import com.dripstore.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    // Inyeccion de dependencias por constructor tradicional
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Listar todos usando bucle FOR escolar (Sin Streams)
    public List<ClienteDTO> obtenerTodos() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<ClienteDTO> dtos = new ArrayList<>();
        
        for (Cliente c : clientes) {
            ClienteDTO dto = new ClienteDTO();
            dto.setIdCliente(c.getIdCliente());
            dto.setRut(c.getRut());
            dto.setNombres(c.getNombres());
            dto.setApellidos(c.getApellidos());
            dto.setEmail(c.getEmail());
            dto.setTelefono(c.getTelefono());
            dto.setDireccion(c.getDireccion());
            dto.setActivo(c.getActivo());
            dtos.add(dto);
        }
        return dtos;
    }

    // Buscar por ID con mapeo manual clasico
    public ClienteDTO obtenerPorId(Long id) {
        Optional<Cliente> optional = clienteRepository.findById(id);
        if (optional.isPresent()) {
            Cliente c = optional.get();
            ClienteDTO dto = new ClienteDTO();
            dto.setIdCliente(c.getIdCliente());
            dto.setRut(c.getRut());
            dto.setNombres(c.getNombres());
            dto.setApellidos(c.getApellidos());
            dto.setEmail(c.getEmail());
            dto.setTelefono(c.getTelefono());
            dto.setDireccion(c.getDireccion());
            dto.setActivo(c.getActivo());
            return dto;
        }
        return null;
    }

    // Buscar por RUT para el requerimiento cruzado
    public ClienteDTO obtenerPorRut(String rut) {
        Optional<Cliente> optional = clienteRepository.findByRut(rut);
        if (optional.isPresent()) {
            Cliente c = optional.get();
            ClienteDTO dto = new ClienteDTO();
            dto.setIdCliente(c.getIdCliente());
            dto.setRut(c.getRut());
            dto.setNombres(c.getNombres());
            dto.setApellidos(c.getApellidos());
            dto.setEmail(c.getEmail());
            dto.setTelefono(c.getTelefono());
            dto.setDireccion(c.getDireccion());
            dto.setActivo(c.getActivo());
            return dto;
        }
        return null;
    }

    // Guardar cliente nuevo
    public ClienteDTO guardar(ClienteDTO dto) {
        Cliente c = new Cliente();
        c.setRut(dto.getRut());
        c.setNombres(dto.getNombres());
        c.setApellidos(dto.getApellidos());
        c.setEmail(dto.getEmail());
        c.setTelefono(dto.getTelefono());
        c.setDireccion(dto.getDireccion());
        c.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        Cliente guardado = clienteRepository.save(c);
        dto.setIdCliente(guardado.getIdCliente());
        return dto;
    }

    // Actualizar cliente existente
    public ClienteDTO actualizar(Long id, ClienteDTO dto) {
        Optional<Cliente> optional = clienteRepository.findById(id);
        if (optional.isPresent()) {
            Cliente c = optional.get();
            c.setRut(dto.getRut());
            c.setNombres(dto.getNombres());
            c.setApellidos(dto.getApellidos());
            c.setEmail(dto.getEmail());
            c.setTelefono(dto.getTelefono());
            c.setDireccion(dto.getDireccion());
            c.setActivo(dto.getActivo());

            clienteRepository.save(c);
            dto.setIdCliente(c.getIdCliente());
            return dto;
        }
        return null;
    }

    // Eliminar registro
    public boolean eliminar(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}