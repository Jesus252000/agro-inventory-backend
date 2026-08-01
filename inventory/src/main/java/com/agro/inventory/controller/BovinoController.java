package com.agro.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agro.inventory.model.Bovino;
import com.agro.inventory.repository.BovinoRepository;
import com.agro.inventory.service.BovinoService;

@RestController
@RequestMapping("/api/bovinos")
@CrossOrigin(origins = {"http://localhost:5173", "http://192.168.1.14:5173"})
public class BovinoController {

    @Autowired
    private BovinoService bovinoService;

    @Autowired
    private BovinoRepository bovinoRepository;

    // LISTAR TODO EL GANADO DESDE MYSQL
    @GetMapping
    public List<Bovino> obtenerTodosLosBovinos() {
        return bovinoService.listarTodos();
    }

    // REGISTRAR NUEVO ANIMAL
    @PostMapping
    public Bovino registrarBovino(@RequestBody Bovino bovino) {
        return bovinoService.guardarBovino(bovino);
    }

    // ACTUALIZAR ANIMAL EXISTENTE (MODIFICAR)
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarBovino(@PathVariable Long id, @RequestBody Bovino datosNuevos) {
        return bovinoRepository.findById(id).map(bovinoExistente -> {
            bovinoExistente.setTipo(datosNuevos.getTipo());
            bovinoExistente.setRaza(datosNuevos.getRaza());
            bovinoExistente.setPeso(datosNuevos.getPeso());
            bovinoExistente.setUbicacionLote(datosNuevos.getUbicacionLote());
            bovinoExistente.setEstadoSanitario(datosNuevos.getEstadoSanitario());
            bovinoExistente.setImagenUrl(datosNuevos.getImagenUrl());
            bovinoExistente.setParida(datosNuevos.getParida());
            
            if (datosNuevos.getCria() != null) {
                if (bovinoExistente.getCria() == null) {
                    bovinoExistente.setCria(datosNuevos.getCria());
                } else {
                    bovinoExistente.getCria().setFechaNacimiento(datosNuevos.getCria().getFechaNacimiento());
                    bovinoExistente.getCria().setPesoNacimiento(datosNuevos.getCria().getPesoNacimiento());
                    bovinoExistente.getCria().setSexo(datosNuevos.getCria().getSexo());
                    bovinoExistente.getCria().setImagenUrl(datosNuevos.getCria().getImagenUrl());
                }
            } else {
                bovinoExistente.setCria(null);
            }
            
            Bovino actualizado = bovinoService.guardarBovino(bovinoExistente);
            return ResponseEntity.ok(actualizado);
        }).orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR ANIMAL SEGURO POR ID DE MYSQL
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarBovino(@PathVariable Long id) {
        if (bovinoRepository.existsById(id)) {
            bovinoRepository.deleteById(id);
            return ResponseEntity.ok().body("{\"mensaje\": \"Bovino eliminado correctamente\"}");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

