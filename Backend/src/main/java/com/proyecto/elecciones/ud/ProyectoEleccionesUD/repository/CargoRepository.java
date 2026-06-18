package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.CargoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.CandidatoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.CargoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CargoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.CargoCrudRepository;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Cargo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class CargoRepository implements CargoGateway {
    private final CargoCrudRepository cargoCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Optional<CargoModel> findById(Integer id) {
        return cargoCrudRepository.findById(id).map(CargoMapper::toModel);
    }

}
