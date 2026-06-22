package com.minimarket.entity;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ModeloRelacionesTest {

    @Test
    void testRelacionUsuarioRol() {
        Rol rol = new Rol(1L, "ROLE_GERENTE", null);
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("gerente");
        usuario.setPassword("clave");
        usuario.setRoles(Set.of(rol));

        assertEquals(1, usuario.getRoles().size());
        assertTrue(usuario.getRoles().stream().anyMatch(r -> r.getNombre().equals("ROLE_GERENTE")));
        assertEquals(Long.valueOf(1L), rol.getId());
    }

    @Test
    void testRelacionProductoCategoria() {
        Categoria categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNombre("Abarrotes");

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Fideos");
        producto.setPrecio(900.0);
        producto.setStock(50);
        producto.setCategoria(categoria);

        categoria.setProductos(List.of(producto));

        assertEquals("Abarrotes", producto.getCategoria().getNombre());
        assertEquals(1, categoria.getProductos().size());
        assertEquals("Fideos", categoria.getProductos().get(0).getNombre());
    }

    @Test
    void testRelacionVentaDetalleProducto() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("cliente");

        Producto producto = new Producto();
        producto.setId(2L);
        producto.setNombre("Leche");
        producto.setPrecio(1200.0);
        producto.setStock(30);

        DetalleVenta detalle = new DetalleVenta();
        detalle.setId(1L);
        detalle.setProducto(producto);
        detalle.setCantidad(4);
        detalle.setPrecio(1200.0);

        Venta venta = new Venta();
        venta.setId(1L);
        venta.setUsuario(usuario);
        venta.setFecha(new Date());
        venta.setDetalles(List.of(detalle));
        detalle.setVenta(venta);

        assertEquals("cliente", venta.getUsuario().getUsername());
        assertEquals(1, venta.getDetalles().size());
        assertEquals("Leche", venta.getDetalles().get(0).getProducto().getNombre());
        assertEquals(venta, detalle.getVenta());
    }

    @Test
    void testRelacionInventarioProducto() {
        Producto producto = new Producto();
        producto.setId(3L);
        producto.setNombre("Aceite");
        producto.setPrecio(2500.0);
        producto.setStock(20);

        Inventario inventario = new Inventario();
        inventario.setId(1L);
        inventario.setProducto(producto);
        inventario.setCantidad(20);
        inventario.setTipoMovimiento("Entrada");
        inventario.setFechaMovimiento(new Date());

        assertEquals("Aceite", inventario.getProducto().getNombre());
        assertEquals("Entrada", inventario.getTipoMovimiento());
        assertEquals(Integer.valueOf(20), inventario.getCantidad());
    }

    @Test
    void testRelacionCarritoUsuarioProducto() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("comprador");

        Producto producto = new Producto();
        producto.setId(4L);
        producto.setNombre("Pan");
        producto.setPrecio(150.0);
        producto.setStock(100);

        Carrito carrito = new Carrito();
        carrito.setId(1L);
        carrito.setUsuario(usuario);
        carrito.setProducto(producto);
        carrito.setCantidad(6);

        assertEquals("comprador", carrito.getUsuario().getUsername());
        assertEquals("Pan", carrito.getProducto().getNombre());
        assertEquals(Integer.valueOf(6), carrito.getCantidad());
    }
}
