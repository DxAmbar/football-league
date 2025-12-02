package com.example.football.service;

import com.example.football.dto.MarcadorDTO;
import com.example.football.dto.PartidoDTO;
import com.example.football.model.Equipo;
import com.example.football.model.Partido;
import com.example.football.repository.EquipoRepository;
import com.example.football.repository.PartidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;

@Service
public class FootballService {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private PartidoRepository partidoRepository;

    public List<Equipo> getAllEquipos() {
        return equipoRepository.findAll();
    }

    public List<Equipo> searchEquipos(String nombre) {
        return equipoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<PartidoDTO> getPartidosByFecha(LocalDate fecha) {
        List<Partido> partidos = partidoRepository.findByFecha(fecha);
        return partidos.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Transactional
    public void updateMarcador(Long id, MarcadorDTO dto) {
        Partido partido = partidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado con ID: " + id));

        partido.setGolesLocal(dto.getGolesLocal());
        partido.setGolesVisita(dto.getGolesVisita());

        // Update status if needed, e.g., to 'JUGADO'
        if (dto.getGolesLocal() != null && dto.getGolesVisita() != null) {
            partido.setEstado("JUGADO");
        }

        partidoRepository.save(partido);
    }

    private PartidoDTO convertToDTO(Partido partido) {
        PartidoDTO dto = new PartidoDTO();
        dto.setId(partido.getId());
        dto.setFecha(partido.getFecha());
        dto.setHora(partido.getHoraInicio());
        dto.setEquipoLocal(partido.getEquipoLocal().getNombre());
        dto.setEquipoVisita(partido.getEquipoVisita().getNombre());
        dto.setGolesLocal(partido.getGolesLocal());
        dto.setGolesVisita(partido.getGolesVisita());
        return dto;
    }
}
