package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.utp.demo.model.Mascarilla;
import com.utp.demo.service.MascarillaService;

@RestController
@RequestMapping("/mascarillas")
public class MascarillaController {

    private final MascarillaService servicio;

    public MascarillaController(MascarillaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Mascarilla> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Mascarilla obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
