package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.MunicipioGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.MunicipioMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.MunicipioModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.MunicipioCrudRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class MunicipioRepository implements MunicipioGateway {
    private final MunicipioCrudRepository municipioCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Optional<MunicipioModel> findById(Integer id) {
        return municipioCrudRepository.findById(id).map(MunicipioMapper::toModel);
    }
}
