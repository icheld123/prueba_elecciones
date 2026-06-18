package com.proyecto.elecciones.ud.ProyectoEleccionesUD.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthCheckController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {

        return ResponseEntity.ok(
                Map.of(
                        "status", "UP",
                        "timestamp", LocalDateTime.now().toString(),
                        "com/proyecto/elecciones/ud/ProyectoEleccionesUD/service", "Proyecto Elecciones UD"
                )
        );
    }
}