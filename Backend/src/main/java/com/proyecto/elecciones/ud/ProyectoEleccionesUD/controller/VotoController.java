package com.proyecto.elecciones.ud.ProyectoEleccionesUD.controller;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.service.VotoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elecciones2026/votos")
@Tag(name = "Votos", description = "Gestión de votos por candidato y partido")
public class VotoController {

    @Autowired
    private VotoService votoService;

    @Operation(summary = "Listar todos los votos registrados")
    @GetMapping()
    public List<VotoModel> getAllVotos() {
        return votoService.findAll();
    }

    @Operation(summary = "Listar todos los votos registrados por candidato")
    @GetMapping("{candidatoId}")
    public List<VotoModel> getVotosByCandidato(@PathVariable Integer candidatoId) {
        return votoService.findByCandidatoId(candidatoId);
    }

    @Operation(summary = "Conteo de votos por candidato")
    @GetMapping("/candidato/{candidatoId}/conteo")
    public long countVotosByCandidato(@PathVariable Integer candidatoId) {
        return votoService.countByCandidatoId(candidatoId);
    }

    @Operation(summary = "Conteo de votos totales de todos los candidatos de todos los partidos")
    @GetMapping("/conteo")
    public long countVotos() {
        return votoService.countVotos();
    }

    @Operation(summary = "Registrar un voto para un candidato")
    @PostMapping
    public ResponseEntity<VotoModel> createVoto(@RequestBody VotoModel voto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(votoService.save(voto));
    }

    @Operation(summary = "Conteo de votos por partido")
    @GetMapping("/conteo/partido")
    public List<VotoPartidoDTO> countVotosByPartido() {
        return votoService.countVotosByPartido();
    }
}
