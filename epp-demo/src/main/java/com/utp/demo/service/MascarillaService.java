package com.utp.demo.service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.utp.demo.model.Mascarilla;

@Service
public class MascarillaService {

    private List<Mascarilla> lista = new ArrayList<>();

    public MascarillaService() {
        lista.add(new Mascarilla(1, "N95",   "95%", "Nuevo",          "Lote nuevo ingresado - Área de pintura y solventes"));
        lista.add(new Mascarilla(2, "KN95",  "95%", "En uso",         "Asignada a técnica Lucia Vargas - Área de químicos"));
        lista.add(new Mascarilla(3, "N95",   "95%", "Usado para cambio", "Filtro saturado, supera las 8 horas de uso continuo"));
        lista.add(new Mascarilla(4, "FFP2",  "94%", "Nuevo",          "Reserva para visitas y supervisores externos"));
        lista.add(new Mascarilla(5, "KN95",  "95%", "Dado de baja",   "Rotura en la banda elástica, no genera sello facial"));
    }

    public List<Mascarilla> listar() {
        return lista;
    }

    public Mascarilla obtenerPorId(int id) {
        return lista.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
