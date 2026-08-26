package com.platmo.prueba2.app.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.platmo.prueba2.app.model.Usuario;
import com.platmo.prueba2.app.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*") // permite conexiones desde Android
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registrar")
    public ResponseEntity<Map<String, Object>> registrar(@RequestBody Usuario usuario) {
        Map<String, Object> respuesta = usuarioService.registrar(usuario);

        // El service indica el resultado con el flag booleano "ok".
        // Es mas robusto que inspeccionar el texto del mensaje.
        boolean ok = Boolean.TRUE.equals(respuesta.get("ok"));
        if (!ok) {
            return ResponseEntity.badRequest().body(respuesta);
        }

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();
        boolean ok = usuarioService.login(usuario.getNombre(), usuario.getPassword());

        if (ok) {
            respuesta.put("mensaje", "Login exitoso");
            return ResponseEntity.ok(respuesta);
        } else {
            respuesta.put("error", "Nombre o contraseña incorrectos");
            return ResponseEntity.status(401).body(respuesta);
        }
    }
}
