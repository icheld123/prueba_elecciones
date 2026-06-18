package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class VotoPartidoDTO {
    private String partido;
    private Long votos;
}
