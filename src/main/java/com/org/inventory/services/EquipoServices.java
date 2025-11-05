package com.org.inventory.services;

import com.org.inventory.Dtos.EquipoRequest;
import org.springframework.http.ResponseEntity;

public interface EquipoServices {

    ResponseEntity guardarEquipo(EquipoRequest equipoRequest);
}
