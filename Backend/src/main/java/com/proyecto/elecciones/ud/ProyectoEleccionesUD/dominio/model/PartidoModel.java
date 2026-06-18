package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PartidoModel {
    private Integer id;
    private String nombre;
    private String siglas;
    private String descripcion;
    private Boolean activo;
}
