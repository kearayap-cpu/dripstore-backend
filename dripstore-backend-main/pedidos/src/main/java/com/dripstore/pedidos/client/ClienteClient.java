package com.dripstore.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "clientes-service", url = "http://localhost:9081")
public interface ClienteClient {

    @GetMapping("/api/clientes/{id}")
    ResponseEntity<Object> buscarPorId(@PathVariable("id") Long id);

    @GetMapping("/api/clientes/rut/{rut}")
    ResponseEntity<Object> buscarPorRut(@PathVariable("rut") String rut);
}