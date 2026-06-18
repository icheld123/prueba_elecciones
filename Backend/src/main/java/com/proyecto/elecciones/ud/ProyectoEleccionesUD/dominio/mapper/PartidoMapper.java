package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.PartidoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Partido;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Voto;

public class PartidoMapper {
    private PartidoMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Partido toPartido(PartidoModel partidoModel){
        if (partidoModel == null) {
            return null;
        }
        Partido partido = new Partido();
        partido.setId(partidoModel.getId());
        partido.setNombre(partidoModel.getNombre());
        partido.setSiglas(partidoModel.getSiglas());
        partido.setDescripcion(partidoModel.getDescripcion());
        partido.setActivo(partidoModel.getActivo());
        return partido;
    }

    public static PartidoModel toModel(Partido partido) {
        if (partido == null) {
            return null;
        }

        PartidoModel partidoModel = new PartidoModel();
        partidoModel.setId(partido.getId());
        partidoModel.setNombre(partido.getNombre());
        partidoModel.setSiglas(partido.getSiglas());
        partidoModel.setDescripcion(partido.getDescripcion());
        partidoModel.setActivo(partido.getActivo());
        return partidoModel;
    }
}
