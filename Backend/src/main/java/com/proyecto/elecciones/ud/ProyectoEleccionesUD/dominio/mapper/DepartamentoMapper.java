package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.DepartamentoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Departamento;

public class DepartamentoMapper {
    private DepartamentoMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Departamento toDepartamento(DepartamentoModel departamentoModel){
        if (departamentoModel == null) {
            return null;
        }
        Departamento departamento = new Departamento();
        departamento.setId(departamentoModel.getId());
        departamento.setNombre(departamentoModel.getNombre());
        return departamento;
    }

    public static DepartamentoModel toModel(Departamento departamento) {
        if (departamento == null) {
            return null;
        }

        DepartamentoModel departamentoModel = new DepartamentoModel();
        departamentoModel.setId(departamento.getId());
        departamentoModel.setNombre(departamento.getNombre());

        return departamentoModel;
    }
}
