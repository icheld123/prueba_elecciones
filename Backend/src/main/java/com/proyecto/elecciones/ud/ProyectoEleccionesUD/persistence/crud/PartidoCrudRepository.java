package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Partido;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface PartidoCrudRepository extends CrudRepository<Partido, Integer> {
    Optional<Partido> findByNombre(String nombre);

    Optional<Partido> findBySiglas(String siglas);

    List<Partido> findByActivoTrue();

    Optional<Partido> findByIdAndActivoTrue(Integer id);
}
