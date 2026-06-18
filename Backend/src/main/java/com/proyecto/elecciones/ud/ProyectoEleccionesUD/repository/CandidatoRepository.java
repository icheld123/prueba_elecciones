package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.CandidatoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.CandidatoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.CandidatoCrudRepository;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
@AllArgsConstructor
public class CandidatoRepository implements CandidatoGateway {
    private final CandidatoCrudRepository candidatoCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<CandidatoModel> findAll() {
        return candidatoCrudRepository.findByActivoTrue().stream()
                .map(CandidatoMapper::toModel)
                .toList();
    }

    @Override
    public Optional<CandidatoModel> findByDocumento(String documento) {
        return candidatoCrudRepository.findByDocumento(documento)
                .map(CandidatoMapper::toModel);
    }

    @Override
    public CandidatoModel save(CandidatoModel candidatoModel) {
        Candidato candidato = CandidatoMapper.toCandidato(candidatoModel);
        Candidato saved = candidatoCrudRepository.save(candidato);
        return CandidatoMapper.toModel(saved);
    }

    @Override
    public CandidatoModel update(Integer id, CandidatoModel candidato) {
        Candidato entity = candidatoCrudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado con id: " + id));
        entity.setNombre(candidato.getNombre());
        entity.setApellido(candidato.getApellido());
        entity.setDocumento(candidato.getDocumento());
        entity.setPartido(candidato.getPartido());
        entity.setCargo(candidato.getCargo());
        entity.setUbicacion(candidato.getUbicacion());
        entity.setActivo(candidato.getActivo());
        return CandidatoMapper.toModel(candidatoCrudRepository.save(entity));
    }

    @Override
    public void delete(Integer id) {

        Candidato candidato = candidatoCrudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado"));

        candidato.setActivo(false);

        candidatoCrudRepository.save(candidato);
    }

    @Override
    public Optional<CandidatoModel> findById(Integer id){
        return candidatoCrudRepository.findById(id)
                .map(CandidatoMapper::toModel);
    }

}
