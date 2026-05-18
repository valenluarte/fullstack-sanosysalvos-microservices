package com.sanosysalvos.core.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    
    // Atributos obligatorios para la gestión de usuarios y entidades en Sanos y Salvos
    private Long id;
    private String rut;
    private String nombre;
    private String email;
    private String password;     // Se almacenará encriptada en SHA-256 en la base de datos
    private String tipoUsuario;   // Roles del negocio: "DUENO", "VOLUNTARIO", "VETERINARIA", "REFUGIO", "MUNICIPIO"
    private String telefono;
    private String direccion;
}