package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.utp.demo.model.Casco;
import com.utp.demo.service.CascoService;

@RestController
@RequestMapping("/cascos")
public class CascoController {

    private final CascoService servicio;

    public CascoController(CascoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Casco> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Casco obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
