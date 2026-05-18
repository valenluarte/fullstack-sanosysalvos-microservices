package com.sanosysalvos.core.services;

import com.sanosysalvos.core.models.Usuario;
import com.sanosysalvos.core.repositories.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testObtenerPerfilUsuario_Exitoso() {
        // Arrange: Creamos el usuario ficticio alineado a tu modelo de la Fase 3
        Usuario usuarioMock = Usuario.builder()
                .id(1L)
                .nombre("Patricio Dueño")
                .email("patricio@sanosysalvos.cl")
                .build();

        // Mapeamos el comportamiento usando tu método real: buscarPorId
        when(usuarioRepository.buscarPorId(1L)).thenReturn(Optional.of(usuarioMock));

        // Act: Llamamos a tu método real del servicio
        Optional<Usuario> resultadoOptional = usuarioService.obtenerPerfilUsuario(1L);

        // Assert: Validamos el Optional y los datos internos
        assertTrue(resultadoOptional.isPresent(), "El perfil debería existir en el Optional");
        Usuario resultado = resultadoOptional.get();
        assertEquals("Patricio Dueño", resultado.getNombre(), "El nombre del dueño debe coincidir");

        // Verificamos que se haya invocado la persistencia una sola vez
        verify(usuarioRepository, times(1)).buscarPorId(1L);
    }
}