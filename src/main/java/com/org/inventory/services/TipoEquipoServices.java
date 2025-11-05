package com.org.inventory.services;

import org.springframework.http.ResponseEntity;

public interface TipoEquipoServices {
    ResponseEntity guardarTipoEquipo(String tipoEquipo, String marca, String modelo);
}
