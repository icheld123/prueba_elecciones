package com.proyecto.elecciones.ud.ProyectoEleccionesUD.service;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.CandidatoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.CargoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.DepartamentoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.MunicipioGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.CandidatoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CargoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.exception.BusinessException;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.exception.DuplicateException;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.exception.NotFoundException;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatoService {
    @Autowired
    private CandidatoGateway candidatoGateway;
    @Autowired
    private CargoGateway cargoGateway;
    @Autowired
    private MunicipioGateway municipioGateway;
    @Autowired
    private DepartamentoGateway departamentoGateway;

    public List<CandidatoModel> findAll() {
        return candidatoGateway.findAll();
    }

    public Candidato findByDocumento(String documento){
        return candidatoGateway.findByDocumento(documento)
                .map(CandidatoMapper::toCandidato)
                .orElseThrow(() -> new NotFoundException("Candidato no encontrado: " + documento));
    }

    public CandidatoModel save(CandidatoModel candidato) {

        if (candidatoGateway.findByDocumento(candidato.getDocumento()).isPresent()) {
            throw new DuplicateException("Ya existe un candidato con el documento: " + candidato.getDocumento());
        }

        CargoModel cargo = cargoGateway.findById(candidato.getCargo())
                .orElseThrow(() -> new RuntimeException("Cargo no encontrado"));

        switch (cargo.getAmbito()) {
            case "municipal" -> {
                if (candidato.getUbicacion() == null)
                    throw new BusinessException("Debe especificar un municipio para este cargo");
                municipioGateway.findById(candidato.getUbicacion())
                        .orElseThrow(() -> new NotFoundException("Municipio no encontrado"));
            }
            case "departamental" -> {
                if (candidato.getUbicacion() == null)
                    throw new RuntimeException("Debe especificar un departamento para este cargo");
                departamentoGateway.findById(candidato.getUbicacion())
                        .orElseThrow(() -> new RuntimeException("Departamento no encontrado"));
            }
            case "nacional" -> candidato.setUbicacion(null);
        }

        return candidatoGateway.save(candidato);
    }

    public CandidatoModel update(Integer id, CandidatoModel candidato) {

        candidatoGateway.findByDocumento(candidato.getDocumento()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("Ya existe un candidato con el documento: " + candidato.getDocumento());
            }
        });

        CargoModel cargo = cargoGateway.findById(candidato.getCargo())
                .orElseThrow(() -> new RuntimeException("Cargo no encontrado"));

        switch (cargo.getAmbito()) {
            case "municipal" -> {
                if (candidato.getUbicacion() == null)
                    throw new RuntimeException("Debe especificar un municipio para este cargo");
                municipioGateway.findById(candidato.getUbicacion())
                        .orElseThrow(() -> new RuntimeException("Municipio no encontrado"));
            }
            case "departamental" -> {
                if (candidato.getUbicacion() == null)
                    throw new RuntimeException("Debe especificar un departamento para este cargo");
                departamentoGateway.findById(candidato.getUbicacion())
                        .orElseThrow(() -> new RuntimeException("Departamento no encontrado"));
            }
            case "nacional" -> candidato.setUbicacion(null);
        }

        return candidatoGateway.update(id, candidato);
    }

    public void delete(Integer id) {
        candidatoGateway.delete(id);
    }
}
