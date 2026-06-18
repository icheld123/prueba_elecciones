package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.MunicipioModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Municipio;

import java.util.Optional;

public interface MunicipioGateway {
    Optional<MunicipioModel> findById(Integer id);
}