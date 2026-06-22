package com.minimarket.service.impl;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("juan");
        usuario.setPassword("1234");
        usuario.setRoles(Set.of(new Rol("ROLE_EMPLEADO")));
    }

    @Test
    void testFindById_RetornaUsuarioCuandoExiste() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("juan", resultado.get().getUsername());
        assertEquals("1234", resultado.get().getPassword());
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void testFindById_RetornaVacioCuandoNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Usuario> resultado = usuarioService.findById(99L);

        assertTrue(resultado.isEmpty());
        verify(usuarioRepository).findById(99L);
    }

    @Test
    void testFindByUsername_RetornaUsuarioCuandoExiste() {
        when(usuarioRepository.findByUsername("juan")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findByUsername("juan");

        assertTrue(resultado.isPresent());
        assertEquals("juan", resultado.get().getUsername());
        verify(usuarioRepository).findByUsername("juan");
    }

    @Test
    void testSave_GuardaUsuarioConDatosCompletos() {
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        Usuario resultado = usuarioService.save(usuario);

        assertNotNull(resultado);
        assertEquals("juan", resultado.getUsername());
        assertEquals("1234", resultado.getPassword());
        assertEquals(1, resultado.getRoles().size());
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void testFindAll_RetornaListaDeUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));

        List<Usuario> resultado = usuarioService.findAll();

        assertEquals(1, resultado.size());
        assertEquals("juan", resultado.get(0).getUsername());
        verify(usuarioRepository).findAll();
    }

    @Test
    void testDeleteById_EliminaUsuario() {
        usuarioService.deleteById(1L);

        verify(usuarioRepository).deleteById(1L);
    }
}
