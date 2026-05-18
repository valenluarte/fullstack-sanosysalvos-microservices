package com.sanosysalvos.core.services;

import com.sanosysalvos.core.models.Usuario;
import com.sanosysalvos.core.repositories.UsuarioRepository;
import com.sanosysalvos.core.repositories.OracleUsuarioRepositoryImpl;
import java.util.Optional;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Constructor por defecto para que producción use Oracle Cloud directamente
    public UsuarioService() {
        this.usuarioRepository = new OracleUsuarioRepositoryImpl();
    }

    // Constructor sobrecargado que usará Mockito para inyectar el repositorio falso
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String registrarNuevoUsuario(Usuario usuario) {
        if (usuario.getEmail() == null || usuario.getPassword() == null) {
            return "ERROR: Email y password son obligatorios.";
        }
        usuarioRepository.registrar(usuario);
        return "SUCCESS: Usuario registrado exitosamente bajo el rol de " + usuario.getTipoUsuario();
    }

    public Optional<Usuario> obtenerPerfilUsuario(Long id) {
        return usuarioRepository.buscarPorId(id);
    }
}