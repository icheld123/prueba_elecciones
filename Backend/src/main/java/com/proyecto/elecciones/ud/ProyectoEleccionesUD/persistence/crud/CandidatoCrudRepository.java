package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;


public interface CandidatoCrudRepository extends CrudRepository<Candidato, Integer> {
    Optional<Candidato> findByDocumento(String documento);
    List<Candidato> findByActivoTrue();

    Optional<Candidato> findByIdAndActivoTrue(Integer id);
}
