package com.org.inventory.services;

import org.springframework.http.ResponseEntity;

public interface LocalizacionServices {
    ResponseEntity guardarLocalizacion(String nomLocalizacion, Integer idServicioSede);
}
