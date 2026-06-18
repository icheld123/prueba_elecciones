package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.MunicipioModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Municipio;

public class MunicipioMapper {
    private MunicipioMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Municipio toMunicipio(MunicipioModel municipioModel){
        if (municipioModel == null) {
            return null;
        }
        Municipio municipio = new Municipio();
        municipio.setId(municipioModel.getId());
        municipio.setNombre(municipioModel.getNombre());
        municipio.setDepartamento(municipioModel.getDepartamento());
        return municipio;
    }

    public static MunicipioModel toModel(Municipio municipio) {
        if (municipio == null) {
            return null;
        }

        MunicipioModel municipioModel = new MunicipioModel();
        municipioModel.setId(municipio.getId());
        municipioModel.setNombre(municipio.getNombre());
        municipioModel.setDepartamento(municipio.getDepartamento());

        return municipioModel;
    }
}
