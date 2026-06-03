package com.dripstore.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "vendedores-service", url = "http://localhost:9083")
public interface VendedorClient {

    @GetMapping("/api/vendedores/{id}")
    ResponseEntity<Object> buscarPorId(@PathVariable("id") Long id);
}