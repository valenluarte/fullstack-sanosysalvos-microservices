package com.sanosysalvos.core.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mascota {
    private Long id;
    private String nombre;
    private String raza;
    private String color;
    private String tamano;     // "PEQUENO", "MEDIANO", "GRANDE"
    private int edadAproximada;
    private Long duenoId;      // Vinculación lógica (FK) al servicio de usuarios
}