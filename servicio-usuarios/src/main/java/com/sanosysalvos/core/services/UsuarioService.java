package com.sanosysalvos.core.services;

import com.sanosysalvos.core.models.Usuario;
import com.sanosysalvos.core.repositories.UsuarioRepository;
import com.sanosysalvos.core.repositories.OracleUsuarioRepositoryImpl;
import java.util.Optional;

public class UsuarioService {

    // Instanciamos la implementación del repositorio
    private final UsuarioRepository usuarioRepository = new OracleUsuarioRepositoryImpl();

    public String registrarNuevoUsuario(Usuario usuario) {
        // Validación básica de negocio: Verificar campos requeridos
        if (usuario.getEmail() == null || usuario.getPassword() == null) {
            return "ERROR: Email y password son obligatorios.";
        }
        
        // Ejecutar el registro a través de la persistencia aislada
        usuarioRepository.registrar(usuario);
        return "SUCCESS: Usuario registrado exitosamente bajo el rol de " + usuario.getTipoUsuario();
    }

    public Optional<Usuario> obtenerPerfilUsuario(Long id) {
        return usuarioRepository.buscarPorId(id);
    }
}