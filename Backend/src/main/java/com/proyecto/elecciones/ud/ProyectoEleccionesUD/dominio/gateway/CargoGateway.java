package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CargoModel;

import java.util.Optional;

public interface CargoGateway {
    Optional<CargoModel> findById(Integer idCargo);
}
