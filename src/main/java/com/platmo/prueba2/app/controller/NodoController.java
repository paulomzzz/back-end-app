package com.platmo.prueba2.app.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.platmo.prueba2.app.model.Nodo;
import com.platmo.prueba2.app.service.NodoService;

import java.util.List;

@RestController
@RequestMapping("/nodos")
@CrossOrigin("*")
public class NodoController {

    @Autowired
    private NodoService nodoService;

    @GetMapping
    public List<Nodo> listar() {
        return nodoService.listar();
    }

    @PostMapping
    public Nodo guardar(@RequestBody Nodo nodo) {
        return nodoService.guardar(nodo);
    }
}
