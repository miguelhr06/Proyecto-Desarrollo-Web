package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.utp.demo.model.Guante;
import com.utp.demo.service.GuanteService;

@RestController
@RequestMapping("/guantes")
public class GuanteController {

    private final GuanteService servicio;

    public GuanteController(GuanteService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Guante> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Guante obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
