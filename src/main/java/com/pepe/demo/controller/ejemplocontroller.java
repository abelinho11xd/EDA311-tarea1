package com.pepe.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ejemplocontroller {

    @GetMapping("/hola")
    public String hola() {
        return "hola a todos";
    }
}
