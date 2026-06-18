package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.crud;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Voto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VotoCrudRepository extends CrudRepository<Voto, Integer> {
    @Query("SELECT v FROM Voto v WHERE v.candidato = :candidatoId")
    List<Voto> findByCandidatoId(@Param("candidatoId") Integer candidatoId);
    @Query("SELECT COUNT(v) FROM Voto v WHERE v.candidato = :candidatoId")
    long countByCandidatoId(@Param("candidatoId") Integer candidatoId);
    @Query("SELECT COUNT(v) FROM Voto v")
    long countVotos();
    @Query("SELECT new com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.DTO.VotoPartidoDTO(p.nombre, COUNT(v)) " +
            "FROM Voto v " +
            "JOIN Candidato c ON v.candidato = c.id " +
            "JOIN Partido p ON c.partido = p.id " +
            "GROUP BY p.nombre")
    List<VotoPartidoDTO> countVotosByPartido();
}
