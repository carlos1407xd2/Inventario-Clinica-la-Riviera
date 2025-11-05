package com.org.inventory.repositories;


import com.org.inventory.persistence.entities.ServicioSede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioSedeRepository extends JpaRepository<ServicioSede, Integer> {
    public ServicioSede findBynomServicioSede(String name);
}
