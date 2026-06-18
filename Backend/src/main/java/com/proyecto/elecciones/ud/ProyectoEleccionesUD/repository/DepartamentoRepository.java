package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.DepartamentoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.DepartamentoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.MunicipioMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.DepartamentoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.DepartamentoCrudRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class DepartamentoRepository implements DepartamentoGateway {
    private final DepartamentoCrudRepository departamentoCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Optional<DepartamentoModel> findById(Integer id) {
        return departamentoCrudRepository.findById(id).map(DepartamentoMapper::toModel);
    }
}
