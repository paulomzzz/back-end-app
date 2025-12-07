package com.platmo.prueba2.app.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.platmo.prueba2.app.model.Nodo;
import com.platmo.prueba2.app.repository.NodoRepository;

import java.util.List;

@Service
public class NodoService {

    @Autowired
    private NodoRepository nodoRepository;

    public List<Nodo> listar() {
        return nodoRepository.findAll();
    }

    public Nodo guardar(Nodo nodo) {
        return nodoRepository.save(nodo);
    }
}
