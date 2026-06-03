package com.dripstore.vendedores.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dripstore.vendedores.model.Vendedor;

public interface VendedorRepository extends JpaRepository<Vendedor, Long> {
}