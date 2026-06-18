package com.proyecto.elecciones.ud.ProyectoEleccionesUD.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

}
