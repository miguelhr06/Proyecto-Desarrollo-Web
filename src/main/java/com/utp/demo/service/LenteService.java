package com.utp.demo.service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.utp.demo.model.Lente;

@Service
public class LenteService {

    private List<Lente> lista = new ArrayList<>();

    public LenteService() {
        lista.add(new Lente(1, "Panorámico", "Transparente", "Nuevo",           "Entregado a operario Rosa Huanca - Área de ensamble"));
        lista.add(new Lente(2, "Estándar",   "Oscuro",       "En uso",          "Asignado a soldador Jorge Condori - Protección UV"));
        lista.add(new Lente(3, "Panorámico", "Transparente", "Rayado",          "Rayones en zona central, visibilidad reducida, para cambio"));
        lista.add(new Lente(4, "Estándar",   "Transparente", "Nuevo",           "Stock disponible - Área de laboratorio"));
        lista.add(new Lente(5, "Panorámico", "Oscuro",       "En mantenimiento","Limpieza profunda de armazón, disponible en 2 días"));
    }

    public List<Lente> listar() {
        return lista;
    }

    public Lente obtenerPorId(int id) {
        return lista.stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
