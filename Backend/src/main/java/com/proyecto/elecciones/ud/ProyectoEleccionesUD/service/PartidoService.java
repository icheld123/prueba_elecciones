package com.proyecto.elecciones.ud.ProyectoEleccionesUD.service;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.gateway.PartidoGateway;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.PartidoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartidoService {
    @Autowired
    private PartidoGateway partidoGateway;

    public List<PartidoModel> findAll() {
        return partidoGateway.findAll();
    }

    public PartidoModel save(PartidoModel partido) {

        if (partidoGateway.findByNombre(partido.getNombre()).isPresent()) {
            throw new RuntimeException(
                    "Ya existe un partido con el nombre: "
                            + partido.getNombre()
            );
        }

        if (partidoGateway.findBySiglas(partido.getSiglas()).isPresent()) {
            throw new RuntimeException(
                    "Ya existe un partido con las siglas: "
                            + partido.getSiglas()
            );
        }
        partido.setActivo(true);
        return partidoGateway.save(partido);
    }

    public PartidoModel update(Integer id, PartidoModel partido) {

        partidoGateway.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        partido.setId(id);

        return partidoGateway.save(partido);
    }

    public void delete(Integer id) {

        PartidoModel partido = partidoGateway.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        partidoGateway.delete(id);
    }

    public PartidoModel findById(Integer id) {
        return partidoGateway.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado con id: " + id));
    }
}
