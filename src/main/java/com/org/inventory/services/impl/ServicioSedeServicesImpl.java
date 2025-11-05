package com.org.inventory.services.impl;

import com.org.inventory.persistence.entities.ServicioSede;
import com.org.inventory.repositories.ServicioSedeRepository;
import com.org.inventory.services.ServicioSedeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioSedeServicesImpl implements ServicioSedeServices {

    @Autowired
    private ServicioSedeRepository servicioSedeRepository;

    @Override
    public String guardarServicioSede(String name) {

        if (validarServicioSede(name)) {
            // Ya existe un registro con ese nombre
            return " El nombre '" + name + "' no puede ser repetido.";
        } else {
            // Si no existe, creamos y guardamos el nuevo registro
            ServicioSede nuevoServicio = new ServicioSede();
            nuevoServicio.setNomServicioSede(name);
            servicioSedeRepository.save(nuevoServicio);
            return " El servicio '" + name + "' se ha guardado correctamente.";
        }
    }
    @Override
    public void borrarServicioSede(String name) {

    }


    @Override
    public boolean validarServicioSede(String name) {
        // Buscar si ya existe un registro con ese nombre
        ServicioSede servicioSede = servicioSedeRepository.findBynomServicioSede(name);
        if (servicioSede != null) {
            // Ya existe un registro con ese nombre
            return true;
        }
        return false;
    }
}
