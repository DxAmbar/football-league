package com.example.football.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class PartidoDTO {
    private Long id;
    private LocalDate fecha;
    private LocalTime hora;
    private String equipoLocal;
    private String equipoVisita;
    private Integer golesLocal;
    private Integer golesVisita;
}
