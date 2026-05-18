package com.sanosysalvos.core.repositories;

import com.sanosysalvos.core.models.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    void registrar(Usuario usuario);
    Optional<Usuario> buscarPorId(Long id);
    Optional<Usuario> buscarPorEmail(String email);
}