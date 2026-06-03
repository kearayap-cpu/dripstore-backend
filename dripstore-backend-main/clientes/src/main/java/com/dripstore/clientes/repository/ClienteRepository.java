package com.dripstore.clientes.repository;

import com.dripstore.clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // Consulta automatica que busca un cliente por su RUT. 
    // La usaremos mas adelante desde el servicio de Pedidos.
    Optional<Cliente> findByRut(String rut);
}