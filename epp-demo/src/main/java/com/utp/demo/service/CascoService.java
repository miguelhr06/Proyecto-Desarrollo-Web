package com.utp.demo.service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.utp.demo.model.Casco;

@Service
public class CascoService {

    private List<Casco> lista = new ArrayList<>();

    public CascoService() {
        lista.add(new Casco(1, "3M", "M", "Nuevo",        "Entregado al operario Luis Quispe - Área de construcción"));
        lista.add(new Casco(2, "Honeywell", "L", "Nuevo",  "Entregado al operario Juan Mamani - Área de soldadura"));
        lista.add(new Casco(3, "MSA", "S", "En uso",       "Asignado a supervisora Ana Torres - Turno mañana"));
        lista.add(new Casco(4, "3M", "L", "Dañado",        "Golpe en la parte frontal, retirado de circulación"));
        lista.add(new Casco(5, "Honeywell", "M", "En uso", "Asignado a operario Carlos Ramos - Área de almacén"));
    }

    public List<Casco> listar() {
        return lista;
    }

    public Casco obtenerPorId(int id) {
        return lista.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
