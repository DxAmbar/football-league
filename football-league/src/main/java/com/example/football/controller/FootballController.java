package com.example.football.controller;

import com.example.football.dto.MarcadorDTO;
import com.example.football.dto.PartidoDTO;
import com.example.football.model.Equipo;
import com.example.football.service.FootballService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FootballController {

    @Autowired
    private FootballService footballService;

    @GetMapping("/equipos")
    public ResponseEntity<List<Equipo>> getAllEquipos() {
        return ResponseEntity.ok(footballService.getAllEquipos());
    }

    @GetMapping("/equipos/buscar")
    public ResponseEntity<List<Equipo>> searchEquipos(@RequestParam String nombre) {
        return ResponseEntity.ok(footballService.searchEquipos(nombre));
    }

    @GetMapping("/partidos")
    public ResponseEntity<List<PartidoDTO>> getPartidosByFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(footballService.getPartidosByFecha(fecha));
    }

    @PutMapping("/partidos/{id}/marcador")
    public ResponseEntity<Void> updateMarcador(@PathVariable Long id, @RequestBody MarcadorDTO dto) {
        try {
            footballService.updateMarcador(id, dto);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
