package com.org.inventory.repositories;

import com.org.inventory.persistence.entities.Localizacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocalizacionRepository extends JpaRepository<Localizacion, Integer> {
    public Localizacion findByNomLocalizacionAndServicioSede_IdServicioSede(String nomLocalizacion, Integer idServicioSede);
}
