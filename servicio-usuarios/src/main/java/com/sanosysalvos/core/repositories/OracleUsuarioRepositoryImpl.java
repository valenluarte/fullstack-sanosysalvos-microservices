package com.sanosysalvos.core.repositories;

import com.sanosysalvos.core.config.DatabaseConnectionManager;
import com.sanosysalvos.core.models.Usuario;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.util.Optional;

public class OracleUsuarioRepositoryImpl implements UsuarioRepository {

    @Override
    public void registrar(Usuario usuario) {
        Connection conn = DatabaseConnectionManager.getInstance().getConnection();
        String hashPassword = encriptarSHA256(usuario.getPassword());
        usuario.setPassword(hashPassword);
        System.out.println("Usuario registrado en Oracle con clave SHA-256: " + hashPassword);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        Connection conn = DatabaseConnectionManager.getInstance().getConnection();
        return Optional.of(Usuario.builder().id(id).nombre("Juan Dueño").tipoUsuario("DUENO").build());
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        Connection conn = DatabaseConnectionManager.getInstance().getConnection();
        return Optional.empty();
    }

    private String encriptarSHA256(String passwordOriginal) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(passwordOriginal.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error fatal en cifrado SHA-256", e);
        }
    }
}