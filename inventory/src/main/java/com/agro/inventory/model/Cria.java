package com.agro.inventory.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "crias")
@Data
public class Cria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "peso_nacimiento", nullable = false)
    private Double pesoNacimiento;

    @Column(nullable = false)
    private String sexo;

    // CORRECCIÓN MAESTRA: Máxima capacidad para la foto de la cría
    @Lob
    @Column(name = "imagen_url", columnDefinition = "LONGTEXT")
    private String imagenUrl;
}


