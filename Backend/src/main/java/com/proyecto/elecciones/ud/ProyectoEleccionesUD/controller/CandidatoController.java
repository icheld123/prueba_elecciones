package com.proyecto.elecciones.ud.ProyectoEleccionesUD.controller;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.CandidatoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.service.CandidatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elecciones2026/candidatos")
@Tag(name = "Candidatos", description = "Gestión de candidatos electorales")
public class CandidatoController {
    @Autowired
    private CandidatoService candidateService;

    @Operation(summary = "Listar todos los candidatos")
    @GetMapping()
    public List<CandidatoModel> getAllCandidatos() {
        return candidateService.findAll();
    }

    @Operation(summary = "Buscar candidato por documento")
    @GetMapping("{documento}")
    public CandidatoModel getCandidatoByDocumentNumber(@PathVariable String documento) {
        return CandidatoMapper.toModel(candidateService.findByDocumento(documento));
    }

    @Operation(summary = "Registrar nuevo candidato")
    @PostMapping
    public ResponseEntity<CandidatoModel> createCandidato(@RequestBody CandidatoModel candidato) {
        return ResponseEntity.status(HttpStatus.CREATED).body(candidateService.save(candidato));
    }

    @Operation(summary = "Actualizar candidato")
    @PutMapping("/{id}")
    public ResponseEntity<CandidatoModel> updateCandidato(
            @PathVariable Integer id,
            @RequestBody CandidatoModel candidato) {
        return ResponseEntity.ok(candidateService.update(id, candidato));
    }

    @Operation(summary = "Eliminar candidato")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidato(@PathVariable Integer id) {
        candidateService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
