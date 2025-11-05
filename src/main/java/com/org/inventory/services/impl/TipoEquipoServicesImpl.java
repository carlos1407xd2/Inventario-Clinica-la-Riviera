package com.org.inventory.services.impl;

import com.org.inventory.persistence.entities.TipoEquipo;
import com.org.inventory.repositories.TipoEquipoRepository;
import com.org.inventory.services.TipoEquipoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TipoEquipoServicesImpl implements TipoEquipoServices {


    @Autowired
    private TipoEquipoRepository tipoEquipoRepository;

    @Override
    public ResponseEntity guardarTipoEquipo(String tipoEquipo, String marca, String modelo) {

        TipoEquipo newTipoEquipo = new TipoEquipo();
        newTipoEquipo.setTipoEquipo(tipoEquipo);
        newTipoEquipo.setMarca(marca);
        newTipoEquipo.setModelo(modelo);
        tipoEquipoRepository.save(newTipoEquipo);

        return ResponseEntity.status(HttpStatus.OK).body("El tipo de equipo se ha guardado satisfactoriamente");
    }
}
