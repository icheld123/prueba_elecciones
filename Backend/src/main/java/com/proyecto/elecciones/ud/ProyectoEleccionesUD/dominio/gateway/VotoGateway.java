package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Voto;

import java.util.List;

public interface VotoGateway {
    List<Voto> findAll();
    List<Voto> findByCandidatoId(Integer candidatoId);
    long countByCandidatoId(Integer candidatoId);
    long countVotos();
    VotoModel save(VotoModel voto);
    List<VotoPartidoDTO> countVotosByPartido();
}
