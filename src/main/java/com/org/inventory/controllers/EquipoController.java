package com.org.inventory.controllers;

import com.org.inventory.Dtos.EquipoRequest;
import com.org.inventory.services.EquipoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/equipo")
public class EquipoController {

    @Autowired
    private EquipoServices equipoServices;

    @PostMapping("/guardar")
    public ResponseEntity guardarEquipo(@RequestBody EquipoRequest equipoRequest) {
        return equipoServices.guardarEquipo(equipoRequest);
    }
}

