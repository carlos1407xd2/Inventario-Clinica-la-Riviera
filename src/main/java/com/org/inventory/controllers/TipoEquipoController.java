package com.org.inventory.controllers;

import com.org.inventory.services.TipoEquipoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/tipo-equipo")
public class TipoEquipoController {

    @Autowired
    private TipoEquipoServices tipoEquipoServices;

    @PostMapping("/guardar")
    public ResponseEntity guardarServicioSede(@RequestParam String tipoEquipo, String marca, String modelo) {
        return tipoEquipoServices.guardarTipoEquipo(tipoEquipo, marca, modelo);
    }
}
