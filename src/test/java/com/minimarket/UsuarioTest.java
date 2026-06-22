package com.minimarket;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    void testCrearUsuarioConDatosCompletos() {
        Set<Rol> roles = Set.of(new Rol("ROLE_GERENTE"));

        Usuario usuario = new Usuario();
        usuario.setUsername("adminUser");
        usuario.setPassword("securePassword123");
        usuario.setRoles(roles);

        assertNotNull(usuario);
        assertEquals("adminUser", usuario.getUsername());
        assertEquals("securePassword123", usuario.getPassword());
        assertEquals(1, usuario.getRoles().size());
        assertTrue(usuario.getRoles().stream().anyMatch(r -> r.getNombre().equals("ROLE_GERENTE")));
    }

    @Test
    void testUsuarioConMismosDatos() {
        Usuario usuario1 = new Usuario();
        usuario1.setId(1L);
        usuario1.setUsername("adminUser");
        usuario1.setPassword("securePassword123");

        Usuario usuario2 = new Usuario();
        usuario2.setId(1L);
        usuario2.setUsername("adminUser");
        usuario2.setPassword("securePassword123");

        assertEquals(usuario1.getId(), usuario2.getId());
        assertEquals(usuario1.getUsername(), usuario2.getUsername());
        assertEquals(usuario1.getPassword(), usuario2.getPassword());
    }

    @Test
    void testAgregarMultiplesRoles() {
        Usuario usuario = new Usuario();
        usuario.setUsername("user1");
        usuario.setPassword("password");

        Rol roleCliente = new Rol("ROLE_CLIENTE");
        Rol roleEmpleado = new Rol("ROLE_EMPLEADO");
        usuario.setRoles(Set.of(roleCliente, roleEmpleado));

        assertEquals(2, usuario.getRoles().size());
        assertTrue(usuario.getRoles().stream().anyMatch(r -> r.getNombre().equals("ROLE_CLIENTE")));
        assertTrue(usuario.getRoles().stream().anyMatch(r -> r.getNombre().equals("ROLE_EMPLEADO")));
    }
}
