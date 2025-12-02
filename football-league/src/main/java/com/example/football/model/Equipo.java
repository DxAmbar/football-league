package com.example.football.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "equipos")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "anio_fundacion", nullable = false)
    private Integer anioFundacion;

    @Column(name = "comuna_local", nullable = false, length = 80)
    private String comunaLocal;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String historia;
}
