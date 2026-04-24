package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.utp.demo.model.Zapato;
import com.utp.demo.service.ZapatoService;

@RestController
@RequestMapping("/zapatos")
public class ZapatoController {

    private final ZapatoService servicio;

    public ZapatoController(ZapatoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Zapato> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Zapato obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
