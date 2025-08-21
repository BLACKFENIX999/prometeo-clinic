package com.prometeo.clinic.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // Devuelve index.html
    }
    
    @GetMapping("/bienvenida")
    public String bienvenida() {
        return "bienvenida"; // Devuelve bienvenida.html
    }
}