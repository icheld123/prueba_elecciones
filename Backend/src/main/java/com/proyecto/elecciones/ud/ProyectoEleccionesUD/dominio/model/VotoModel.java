package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Setter
@Getter
public class VotoModel {

    private Integer id_voto;
    private Integer candidato;
    private Timestamp fecha_hora;
}
