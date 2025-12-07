package com.platmo.prueba2.app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.platmo.prueba2.app.model.Nodo;

public interface NodoRepository extends JpaRepository<Nodo, Long> {}
