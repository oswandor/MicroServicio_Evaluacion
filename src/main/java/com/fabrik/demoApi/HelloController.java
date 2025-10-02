package com.fabrik.demoApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hola")
    public String hola() {
        return "Hola mundo";
    }

    // Root path convenience
    @GetMapping("/")
    public String root() {
        return "Hola mundo bienvenido banco";
    }
}
