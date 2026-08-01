package com.agro.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.agro.inventory.model.Bovino;

@Repository
public interface BovinoRepository extends JpaRepository<Bovino, Long> {
    // Al heredar de JpaRepository, ya tienes listos métodos como save(), findAll(), deleteById(), etc.
}
