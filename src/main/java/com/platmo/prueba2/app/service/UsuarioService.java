package com.platmo.prueba2.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.platmo.prueba2.app.model.Usuario;
import com.platmo.prueba2.app.repository.UsuarioRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Registra un nuevo usuario con validaciones simples
     * @param usuario Usuario a registrar
     * @return Map con el mensaje de resultado
     */
    public Map<String, Object> registrar(Usuario usuario) {
        Map<String, Object> respuesta = new HashMap<>();

        // 🔹 Validar que los campos no estén vacíos
        if (usuario.getNombre() == null || usuario.getNombre().isEmpty() ||
            usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
            respuesta.put("mensaje", "❌ Faltan datos");
            return respuesta;
        }

        // 🔹 Verificar si el usuario ya existe
        Optional<Usuario> existente = usuarioRepository.findByNombre(usuario.getNombre());
        if (existente.isPresent()) {
            respuesta.put("mensaje", "⚠️ Nombre de usuario ya existe");
            return respuesta;
        }

        // 🔹 Guardar nuevo usuario
        usuarioRepository.save(usuario);
        respuesta.put("mensaje", "✅ Usuario registrado correctamente");
        return respuesta;
    }

    /**
     * Verifica si un usuario existe y la contraseña coincide
     */
    public boolean login(String nombre, String password) {
        System.out.println("Intentando login con: " + nombre + " / " + password);
        Optional<Usuario> usuario = usuarioRepository.findByNombre(nombre);

        if (usuario.isEmpty()) {
            System.out.println("Usuario no encontrado");
            return false;
        }

        System.out.println("Usuario encontrado: " + usuario.get().getNombre());
        return usuario.get().getPassword().equals(password);
    }
}
