package com.agro.inventory.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "bovinos")
@Data
public class Bovino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "marca_arete", nullable = false, unique = true)
    private String marcaArete;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private String raza;

    @Column(nullable = false)
    private Double peso;

    @Column(name = "ubicacion_lote", nullable = false)
    private String ubicacionLote;

    @Column(name = "estado_sanitario", nullable = false)
    private String estadoSanitario;

    // CORRECCIÓN MAESTRA: Forzamos a MySQL a otorgar la máxima capacidad de almacenamiento de texto (4 Gigabytes)
    @Lob
    @Column(name = "imagen_url", columnDefinition = "LONGTEXT")
    private String imagenUrl;

    @Column(nullable = false)
    private Boolean parida = false;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cria_id", referencedColumnName = "id")
    private Cria cria;
}
