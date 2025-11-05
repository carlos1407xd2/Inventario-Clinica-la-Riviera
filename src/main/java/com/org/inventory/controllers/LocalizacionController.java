package com.org.inventory.controllers;

import com.org.inventory.services.LocalizacionServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/localizacion")
public class LocalizacionController {

    @Autowired
    private LocalizacionServices localizacionServices;

    @PostMapping("/guardar")
    public ResponseEntity guardarLocalizacion(@RequestParam String nomLocalizacion, @RequestParam Integer idServicioSede) {
        return localizacionServices.guardarLocalizacion(nomLocalizacion, idServicioSede);
    }
}