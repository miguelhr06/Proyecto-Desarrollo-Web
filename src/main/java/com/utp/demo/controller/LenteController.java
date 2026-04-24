package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.utp.demo.model.Lente;
import com.utp.demo.service.LenteService;

@RestController
@RequestMapping("/lentes")
public class LenteController {

    private final LenteService servicio;

    public LenteController(LenteService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Lente> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Lente obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
