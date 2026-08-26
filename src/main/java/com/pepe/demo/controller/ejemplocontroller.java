package com.pepe.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ejemplocontroller {

    int[] edades = {20, 19, 30, 10, 18};

    @GetMapping("/hola")
    public String hola() {
        return "hola a todos";
    }

    @GetMapping("/edades")
    public int[] getEdades() {
        return edades;
    }
    // Request param http://localhost:8080/api/edad?num=30
    // Path variable http://localhost;8080/api/edad/30
    @GetMapping("/agregarEdad/{edadNueva}")
public int[] agregarEda(@PathVariable int edadNueva) {

    int[] edadesExtendido = new int[6];

    for (int i = 0; i < 5; i++) {
        edadesExtendido[i] = edades[i];
    }

    edadesExtendido[5] = edadNueva;

    return edadesExtendido;
}

}
