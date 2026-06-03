package com.dripstore.zapatillas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dripstore.zapatillas.model.Zapatilla;

@Repository
public interface ZapatillaRepository extends JpaRepository<Zapatilla, Long> {
}