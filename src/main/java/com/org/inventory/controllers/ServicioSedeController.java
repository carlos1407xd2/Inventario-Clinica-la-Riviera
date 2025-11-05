package com.org.inventory.controllers;

import com.org.inventory.services.ServicioSedeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/servicioSede")
public class ServicioSedeController {

    @Autowired
    private ServicioSedeServices servicioSedeServices;

    @PostMapping("/guardar")
    public String guardarServicioSede(@RequestParam String name) {
        return servicioSedeServices.guardarServicioSede(name);
    }

}


