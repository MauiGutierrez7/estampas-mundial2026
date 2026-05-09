package com.album.mundial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estampas")
public class EstampaController {

    @Autowired
    private EstampaRepository repository;

    // Obtener todas
    @GetMapping
    public List<Estampa> getAll() {
        return repository.findAll();
    }

    // Cambiar estado de una estampa (Toggle)
    @PutMapping("/{id}")
    public Estampa toggleEstampa(@PathVariable Long id) {
        Estampa estampa = repository.findById(id).orElseThrow();
        estampa.setObtenida(!estampa.getObtenida()); // Invierte el valor
        return repository.save(estampa);
    }

    // 👇 NUEVO ENDPOINT PARA REPETIDAS 👇
    @PutMapping("/{id}/repetida/{operacion}")
    public Estampa cambiarRepetida(@PathVariable Long id, @PathVariable String operacion) {
        Estampa estampa = repository.findById(id).orElseThrow();
        int actuales = estampa.getRepetidas() == null ? 0 : estampa.getRepetidas();

        if ("sumar".equals(operacion)) {
            estampa.setRepetidas(actuales + 1);
            estampa.setObtenida(true); // Lógica: Si la tienes repetida, obvio ya la tienes en el álbum
        } else if ("restar".equals(operacion) && actuales > 0) {
            estampa.setRepetidas(actuales - 1);
        }

        return repository.save(estampa);
    }
}
