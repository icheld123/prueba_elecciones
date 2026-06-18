package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.DepartamentoModel;

import java.util.Optional;

public interface DepartamentoGateway {
    Optional<DepartamentoModel> findById(Integer id);
}
