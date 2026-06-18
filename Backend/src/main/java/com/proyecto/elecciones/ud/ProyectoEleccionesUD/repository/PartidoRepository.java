package com.proyecto.elecciones.ud.ProyectoEleccionesUD.repository;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.PartidoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper.PartidoMapper;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.PartidoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud.PartidoCrudRepository;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Partido;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
@AllArgsConstructor
public class PartidoRepository implements PartidoGateway {
    private final PartidoCrudRepository partidoCrudRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<PartidoModel> findAll() {
        return partidoCrudRepository.findByActivoTrue()
                .stream()
                .map(partido -> objectMapper.convertValue(partido, PartidoModel.class))
                .toList();
    }

    @Override
    public Optional<PartidoModel> findById(Integer id) {
        return partidoCrudRepository.findById(id).map(PartidoMapper::toModel);
    }

    @Override
    public Optional<PartidoModel> findByNombre(String nombre) {
        return partidoCrudRepository.findByNombre(nombre)
                .map(partido -> objectMapper.convertValue(partido, PartidoModel.class));
    }

    @Override
    public Optional<PartidoModel> findBySiglas(String siglas) {
        return partidoCrudRepository.findBySiglas(siglas)
                .map(partido -> objectMapper.convertValue(partido, PartidoModel.class));
    }

    @Override
    public PartidoModel save(PartidoModel partido) {

        Partido partidoEntity =
                objectMapper.convertValue(partido, Partido.class);

        Partido partidoGuardado =
                partidoCrudRepository.save(partidoEntity);

        return objectMapper.convertValue(
                partidoGuardado,
                PartidoModel.class
        );
    }

    @Override
    public void delete(Integer id) {

        Partido partido = partidoCrudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        partido.setActivo(false);

        partidoCrudRepository.save(partido);
    }


}
