package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Voto;

public class VotoMapper {
    private VotoMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Voto toVoto(VotoModel votoModel){
        if (votoModel == null) {
            return null;
        }
        Voto voto = new Voto();
        voto.setId_voto(votoModel.getId_voto());
        voto.setCandidato(votoModel.getCandidato());
        voto.setFecha_hora(votoModel.getFecha_hora());
        return voto;
    }

    public static VotoModel toModel(Voto voto) {
        if (voto == null) {
            return null;
        }

        VotoModel votoModel = new VotoModel();
        votoModel.setId_voto(voto.getId_voto());
        votoModel.setCandidato(voto.getCandidato());
        votoModel.setFecha_hora(voto.getFecha_hora());

        return votoModel;
    }
}
