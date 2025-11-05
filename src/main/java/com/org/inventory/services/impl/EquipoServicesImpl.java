package com.org.inventory.services.impl;

import com.org.inventory.Dtos.EquipoRequest;
import com.org.inventory.persistence.entities.Equipo;
import com.org.inventory.persistence.entities.Localizacion;
import com.org.inventory.persistence.entities.ServicioSede;
import com.org.inventory.persistence.entities.TipoEquipo;
import com.org.inventory.repositories.EquipoRepository;
import com.org.inventory.repositories.LocalizacionRepository;
import com.org.inventory.repositories.ServicioSedeRepository;
import com.org.inventory.repositories.TipoEquipoRepository;
import com.org.inventory.services.EquipoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class EquipoServicesImpl implements EquipoServices {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private TipoEquipoRepository tipoEquipoRepository;

    @Autowired
    private LocalizacionRepository localizacionRepository;

    @Autowired
    private ServicioSedeRepository servicioSedeRepository;



    @Override
    public ResponseEntity guardarEquipo(EquipoRequest equipoRequest) {
        // Verificar si ya existe un equipo con la misma serie o inventario
        Equipo equipoExistente = equipoRepository.findBySerieOrInventario(
                equipoRequest.getSerie(),
                equipoRequest.getInventario()
        );

        if (equipoExistente != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un equipo con la misma serie o inventario");
        }

        // Buscar las relaciones por ID
        Optional<TipoEquipo> tipoEquipoOpt = tipoEquipoRepository.findById(equipoRequest.getIdTipoEquipo());
        Optional<ServicioSede> servicioSedeOpt = servicioSedeRepository.findById(equipoRequest.getIdServicioSede());
        Optional<Localizacion> localizacionOpt = localizacionRepository.findById(equipoRequest.getIdLocalizacion());

        // Validar existencia de cada entidad relacionada y devolver mensajes específicos
        if (tipoEquipoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El tipo de equipo con ID " + equipoRequest.getIdTipoEquipo() + " no existe");
        }

        if (servicioSedeOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El servicio o sede con ID " + equipoRequest.getIdServicioSede() + " no existe");
        }

        if (localizacionOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("La localización con ID " + equipoRequest.getIdLocalizacion() + " no existe");
        }

        // Crear nuevo equipo y asignar los valores
        Equipo newEquipo = new Equipo();
        newEquipo.setTipoEquipo(tipoEquipoOpt.get());
        newEquipo.setServicioSede(servicioSedeOpt.get());
        newEquipo.setLocalizacion(localizacionOpt.get());
        newEquipo.setSerie(equipoRequest.getSerie());
        newEquipo.setInventario(equipoRequest.getInventario());
        newEquipo.setFecInstalacion(equipoRequest.getFecInstalacion());

        // Guardar en la base de datos
        equipoRepository.save(newEquipo);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Se ha guardado el equipo exitosamente");
    }



}
