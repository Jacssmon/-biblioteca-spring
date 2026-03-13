package com.holamundo.ejemplo.holamundo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class Holamundocontroller {
    @GetMapping("api/v1/hola")
    public String holaMundo() {
        return "hola Mundo";
    }
    
    
}
