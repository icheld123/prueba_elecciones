package com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Setter
@Getter
@Table(name = "departamento")
public class Departamento {
    @Id
    private Integer id;

    @Column(nullable = false)
    private String nombre;
}
