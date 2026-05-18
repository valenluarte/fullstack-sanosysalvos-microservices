package com.sanosysalvos.core.controllers;

import com.sanosysalvos.core.models.Usuario;
import com.sanosysalvos.core.services.UsuarioService;
import java.util.Optional;

public class UsuarioController {

    private final UsuarioService usuarioService = new UsuarioService();

    /**
     * Endpoint Simulado: POST /api/usuarios/registrar
     * Recibe una solicitud de registro desde el BFF
     */
    public String postRegistrarUsuario(String rut, String nombre, String email, String password, String tipoUsuario) {
        // Uso del Builder Pattern para construir la entidad de manera limpia
        Usuario nuevoUsuario = Usuario.builder()
                .rut(rut)
                .nombre(nombre)
                .email(email)
                .password(password)
                .tipoUsuario(tipoUsuario.toUpperCase())
                .build();

        return usuarioService.registrarNuevoUsuario(nuevoUsuario);
    }

    /**
     * Endpoint Simulado: GET /api/usuarios/{id}
     * Retorna el perfil del dueño, veterinaria o voluntario al BFF
     */
    public Optional<Usuario> getUsuarioPorId(Long id) {
        // Corrección aquí: cambiamos 'obtainPerfilUsuario' por 'obtenerPerfilUsuario'
        return usuarioService.obtenerPerfilUsuario(id);
    }
}