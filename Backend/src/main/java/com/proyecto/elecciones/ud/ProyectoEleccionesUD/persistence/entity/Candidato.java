package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Setter
@Getter
@Table(name = "candidato")
public class Candidato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    private String documento;

    @Column(nullable = false, name = "partido_id")
    private Integer partido;

    @Column(nullable = false, name = "cargo_id")
    private Integer cargo;

    @Column(nullable = false, name = "ubicacion_id")
    private Integer ubicacion;

    @Column(nullable = false)
    private Boolean activo;
}
