package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;

import java.util.List;
import java.util.Optional;

public interface CandidatoGateway {
    List<CandidatoModel> findAll();
    Optional<CandidatoModel> findById(Integer id);
    Optional<CandidatoModel> findByDocumento(String documento);
    CandidatoModel save(CandidatoModel candidatoModel);
    CandidatoModel update(Integer id, CandidatoModel candidato);
    void delete(Integer id);
}
