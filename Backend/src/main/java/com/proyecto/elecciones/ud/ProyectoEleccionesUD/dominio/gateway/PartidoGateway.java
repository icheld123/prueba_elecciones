package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.PartidoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Partido;

import java.util.List;
import java.util.Optional;

public interface PartidoGateway {
    List<PartidoModel> findAll();
    Optional<PartidoModel> findById(Integer id);

    Optional<PartidoModel> findByNombre(String nombre);

    Optional<PartidoModel> findBySiglas(String siglas);

    PartidoModel save(PartidoModel partido);
    void delete(Integer id);
    
}
