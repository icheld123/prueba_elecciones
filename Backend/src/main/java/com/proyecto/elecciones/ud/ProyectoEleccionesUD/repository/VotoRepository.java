package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.VotoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.VotoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.VotoCrudRepository;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Candidato;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Voto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.StreamSupport;

@Repository
@AllArgsConstructor
public class VotoRepository implements VotoGateway {
    private final VotoCrudRepository votoCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<Voto> findAll(){
        return StreamSupport.stream(votoCrudRepository.findAll().spliterator(), false)
                .map(votoData -> objectMapper.convertValue(votoData, Voto.class))
                .toList();
    }
    @Override
    public List<Voto> findByCandidatoId(Integer candidatoId){
        return votoCrudRepository.findByCandidatoId(candidatoId);
    }

    @Override
    public long countByCandidatoId(Integer candidatoId){
        return votoCrudRepository.countByCandidatoId(candidatoId);
    }

    @Override
    public long countVotos(){
        return votoCrudRepository.countVotos();
    }

    @Override
    public VotoModel save(VotoModel voto) {
        Voto entity = VotoMapper.toVoto(voto);
        Voto saved = votoCrudRepository.save(entity);
        return VotoMapper.toModel(saved);
    }

    @Override
    public List<VotoPartidoDTO> countVotosByPartido() {
        return votoCrudRepository.countVotosByPartido();
    }
}
