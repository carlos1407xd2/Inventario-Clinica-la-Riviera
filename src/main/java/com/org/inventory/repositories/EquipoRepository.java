package com.org.inventory.repositories;

import com.org.inventory.persistence.entities.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
    Equipo findBySerieOrInventario(String serie, String inventario);

}
