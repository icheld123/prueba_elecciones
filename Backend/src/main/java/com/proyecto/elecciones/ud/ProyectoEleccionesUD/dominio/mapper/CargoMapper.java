package com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.mapper;

import com.proyecto.elecciones.ud.ProyectoEleccionesUD.dominio.model.CargoModel;
import com.proyecto.elecciones.ud.ProyectoEleccionesUD.persistence.entity.Cargo;

public class CargoMapper {
    private CargoMapper() {
        throw new IllegalStateException("Mapper class");
    }

    public static Cargo toCargo(CargoModel cargoModel){
        if (cargoModel == null) {
            return null;
        }
        Cargo cargo = new Cargo();
        cargo.setId_cargo(cargoModel.getId_cargo());
        cargo.setNombre(cargoModel.getNombre());
        cargo.setAmbito(cargoModel.getAmbito());
        return cargo;
    }

    public static CargoModel toModel(Cargo cargo) {
        if (cargo == null) {
            return null;
        }

        CargoModel cargoModel = new CargoModel();
        cargoModel.setId_cargo(cargo.getId_cargo());
        cargoModel.setNombre(cargo.getNombre());
        cargoModel.setAmbito(cargo.getAmbito());

        return cargoModel;
    }
}
