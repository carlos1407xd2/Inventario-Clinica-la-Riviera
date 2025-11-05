package com.org.inventory.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @PostMapping("/holaPOST")
    public String holaMundo2(@RequestParam String nombre) {
        return "¡Hola "+ nombre + " desde la API con metodo POST!";
    }

    @GetMapping("/holaGET")
    public String holaMundo() {
        return "¡Hola Mundo desde la API con metodo GET!";
    }
}
