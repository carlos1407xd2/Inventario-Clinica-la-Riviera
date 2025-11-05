package com.org.inventory.services.impl;

import com.org.inventory.persistence.entities.Localizacion;
import com.org.inventory.persistence.entities.ServicioSede;
import com.org.inventory.repositories.LocalizacionRepository;
import com.org.inventory.repositories.ServicioSedeRepository;
import com.org.inventory.services.LocalizacionServices;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LocalizacionServicesImpl implements LocalizacionServices {
    @Autowired
    private ServicioSedeRepository servicioSedeRepository;

    @Autowired
    private LocalizacionRepository localizacionRepository;

    @Override
    public ResponseEntity guardarLocalizacion(String nomLocalizacion, Integer idServicioSede) {
        Optional<ServicioSede> servicioSede = servicioSedeRepository.findById(idServicioSede);

        if (servicioSede.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El servicio o sede a la que se quiere asignar la localización no existe");
        }

        Localizacion localizacion = localizacionRepository
                .findByNomLocalizacionAndServicioSede_IdServicioSede(nomLocalizacion, idServicioSede);

        if (localizacion != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("El nombre de la localización '" + nomLocalizacion + "' ya existe en el servicio o sede especificado");
        }

        Localizacion newLocalizacion = new Localizacion();
        newLocalizacion.setNomLocalizacion(nomLocalizacion);
        newLocalizacion.setServicioSede(servicioSede.get());
        localizacionRepository.save(newLocalizacion);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Se ha guardado la localización exitosamente");
    }

}
