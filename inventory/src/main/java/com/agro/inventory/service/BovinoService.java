package com.agro.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agro.inventory.model.Bovino;
import com.agro.inventory.repository.BovinoRepository;

@Service
public class BovinoService {

    @Autowired
    private BovinoRepository bovinoRepository;

    // Método para traer todo el ganado guardado en MySQL
    public List<Bovino> listarTodos() {
        return bovinoRepository.findAll();
    }

    // Método para insertar o actualizar un animal en MySQL
    public Bovino guardarBovino(Bovino bovino) {
        return bovinoRepository.save(bovino);
    }
}
