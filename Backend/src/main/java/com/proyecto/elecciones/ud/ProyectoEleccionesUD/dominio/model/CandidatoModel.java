package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CandidatoModel {
    private Integer id;
    private String nombre;
    private String apellido;
    private String documento;
    private Integer partido;
    private Integer cargo;
    private Integer ubicacion;
    private Boolean activo;
}
