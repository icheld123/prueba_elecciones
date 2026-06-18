package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Data
@Setter
@Getter
@Table(name = "voto")
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id_voto;

    @Column(nullable = false, name = "candidato_id")
    private Integer candidato;

    @Column(nullable = false)
    private Timestamp fecha_hora;
}
