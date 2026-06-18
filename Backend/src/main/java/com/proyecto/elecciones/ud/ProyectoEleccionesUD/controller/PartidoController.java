package com.proyecto.elecciones.ud.ProyectoEleccionesUD.controller;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.PartidoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.service.PartidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elecciones2026/partidos")
@Tag(name = "Partidos", description = "Gestión de partidos políticos")
public class PartidoController {
    @Autowired
    private PartidoService partidoService;

    @Operation(summary = "Listar todos los partidos")
    @GetMapping()
    public List<PartidoModel> getAllPartidos() {
        return partidoService.findAll();
    }

    @Operation(summary = "Buscar partido por documento")
    @GetMapping("/{id}")
    public ResponseEntity<PartidoModel> getPartidoById(@PathVariable Integer id) {
        return ResponseEntity.ok(partidoService.findById(id));
    }

    @Operation(summary = "Registrar nuevo partido")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PartidoModel save(@RequestBody PartidoModel partido) {
        return partidoService.save(partido);
    }

    @Operation(summary = "Actualizar partido")
    @PutMapping("/{id}")
    public PartidoModel update(
            @PathVariable Integer id,
            @RequestBody PartidoModel partido) {

        return partidoService.update(id, partido);
    }

    @Operation(summary = "Eliminar partido")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        partidoService.delete(id);
    }
}
