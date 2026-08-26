package com.platmo.prueba2.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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
     * Codificador de contrasenas.
     * BCrypt genera un hash con "salt" incorporado: la misma contrasena produce
     * hashes distintos cada vez, y el hash NO se puede revertir. Por eso nunca
     * guardamos la contrasena en texto plano.
     */
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Registra un nuevo usuario, guardando la contrasena hasheada.
     *
     * @param usuario Usuario a registrar
     * @return Map con el mensaje de resultado
     */
    public Map<String, Object> registrar(Usuario usuario) {
        Map<String, Object> respuesta = new HashMap<>();

        // Validar que los campos no esten vacios
        if (usuario.getNombre() == null || usuario.getNombre().isBlank() ||
            usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            respuesta.put("ok", false);
            respuesta.put("mensaje", "Faltan datos");
            return respuesta;
        }

        // Verificar si el usuario ya existe
        Optional<Usuario> existente = usuarioRepository.findByNombre(usuario.getNombre());
        if (existente.isPresent()) {
            respuesta.put("ok", false);
            respuesta.put("mensaje", "Nombre de usuario ya existe");
            return respuesta;
        }

        // Hashear la contrasena ANTES de guardarla
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        usuarioRepository.save(usuario);
        respuesta.put("ok", true);
        respuesta.put("mensaje", "Usuario registrado correctamente");
        return respuesta;
    }

    /**
     * Verifica las credenciales de un usuario.
     *
     * Nota de seguridad: no se registran en el log ni el nombre ni la contrasena,
     * y se devuelve el mismo resultado tanto si el usuario no existe como si la
     * contrasena es incorrecta (evita revelar que usuarios existen).
     *
     * @return true si las credenciales son validas
     */
    public boolean login(String nombre, String password) {
        if (nombre == null || password == null) {
            return false;
        }

        Optional<Usuario> usuario = usuarioRepository.findByNombre(nombre);
        if (usuario.isEmpty()) {
            return false;
        }

        // matches() compara la contrasena en claro contra el hash almacenado
        return passwordEncoder.matches(password, usuario.get().getPassword());
    }
}
