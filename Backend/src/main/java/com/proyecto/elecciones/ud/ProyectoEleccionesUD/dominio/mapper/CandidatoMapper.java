package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;

public class CandidatoMapper {
    private CandidatoMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Candidato toCandidato(CandidatoModel candidatoModel){
        if (candidatoModel == null) {
            return null;
        }
        Candidato candidato = new Candidato();
        candidato.setId(candidatoModel.getId());
        candidato.setApellido(candidatoModel.getApellido());
        candidato.setNombre(candidatoModel.getNombre());
        candidato.setCargo(candidatoModel.getCargo());
        candidato.setDocumento(candidatoModel.getDocumento());
        candidato.setPartido(candidatoModel.getPartido());
        candidato.setUbicacion(candidatoModel.getUbicacion());
        candidato.setActivo(candidatoModel.getActivo());
        return candidato;
    }

    public static CandidatoModel toModel(Candidato candidato) {
        if (candidato == null) {
            return null;
        }

        CandidatoModel candidatoModel = new CandidatoModel();
        candidatoModel.setId(candidato.getId());
        candidatoModel.setApellido(candidato.getApellido());
        candidatoModel.setNombre(candidato.getNombre());
        candidatoModel.setCargo(candidato.getCargo());
        candidatoModel.setDocumento(candidato.getDocumento());
        candidatoModel.setPartido(candidato.getPartido());
        candidatoModel.setUbicacion(candidato.getUbicacion());
        candidatoModel.setActivo(candidato.getActivo());

        return candidatoModel;
    }
}
