package com.proyecto.elecciones.ud.ProyectoEleccionesUD.service;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.CandidatoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.VotoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.VotoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CandidatoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.VotoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VotoService {
    @Autowired
    private VotoGateway votoGateway;
    @Autowired
    private CandidatoGateway candidatoGateway;

    public List<VotoModel> findAll() {
        return votoGateway.findAll().stream()
                .map(VotoMapper::toModel)
                .collect(Collectors.toList());
    }

    public List<VotoModel> findByCandidatoId(Integer candidatoId){
        return votoGateway.findByCandidatoId(candidatoId).stream()
                .map(VotoMapper::toModel)
                .collect(Collectors.toList());
    }

    public long countByCandidatoId(Integer candidatoId){
        return votoGateway.countByCandidatoId(candidatoId);
    }

    public long countVotos(){
        return votoGateway.countVotos();
    }

    public VotoModel save(VotoModel voto) {
        CandidatoModel candidato = candidatoGateway.findById(voto.getCandidato())
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado con id: " + voto.getCandidato()));

        if (!candidato.getActivo()) {
            throw new RuntimeException("El candidato no está activo");
        }

        voto.setFecha_hora(new Timestamp(System.currentTimeMillis()));

        return votoGateway.save(voto);
    }

    public List<VotoPartidoDTO> countVotosByPartido() {
        return votoGateway.countVotosByPartido();
    }
}
