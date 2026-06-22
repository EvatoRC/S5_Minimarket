package com.minimarket.service.impl;

import com.minimarket.entity.Carrito;
import com.minimarket.entity.Categoria;
import com.minimarket.entity.DetalleVenta;
import com.minimarket.entity.Inventario;
import com.minimarket.entity.Producto;
import com.minimarket.entity.Rol;
import com.minimarket.repository.CarritoRepository;
import com.minimarket.repository.CategoriaRepository;
import com.minimarket.repository.DetalleVentaRepository;
import com.minimarket.repository.InventarioRepository;
import com.minimarket.repository.ProductoRepository;
import com.minimarket.repository.RolRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ServiciosCrudTest {

    @Mock private CarritoRepository carritoRepository;
    @InjectMocks private CarritoServiceImpl carritoService;

    @Mock private CategoriaRepository categoriaRepository;
    @InjectMocks private CategoriaServiceImpl categoriaService;

    @Mock private DetalleVentaRepository detalleVentaRepository;
    @InjectMocks private DetalleVentaServiceImpl detalleVentaService;

    @Mock private InventarioRepository inventarioRepository;
    @InjectMocks private InventarioServiceImpl inventarioService;

    @Mock private ProductoRepository productoRepository;
    @InjectMocks private ProductoServiceImpl productoService;

    @Mock private RolRepository rolRepository;
    @InjectMocks private RolServiceImpl rolService;

    @Test
    void testCarritoService() {
        Carrito carrito = new Carrito();
        carrito.setId(1L);
        when(carritoRepository.findById(1L)).thenReturn(Optional.of(carrito));
        when(carritoRepository.findAll()).thenReturn(List.of(carrito));
        when(carritoRepository.save(carrito)).thenReturn(carrito);
        when(carritoRepository.findByUsuarioId(1L)).thenReturn(List.of(carrito));

        assertEquals(carrito, carritoService.findById(1L));
        assertEquals(1, carritoService.findAll().size());
        assertEquals(carrito, carritoService.save(carrito));
        assertEquals(1, carritoService.findByUsuarioId(1L).size());
        carritoService.deleteById(1L);
        verify(carritoRepository).deleteById(1L);
    }

    @Test
    void testCategoriaService() {
        Categoria categoria = new Categoria();
        categoria.setId(1L);
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));
        when(categoriaRepository.findAll()).thenReturn(List.of(categoria));
        when(categoriaRepository.save(categoria)).thenReturn(categoria);

        assertEquals(categoria, categoriaService.findById(1L));
        assertEquals(1, categoriaService.findAll().size());
        assertEquals(categoria, categoriaService.save(categoria));
        categoriaService.deleteById(1L);
        verify(categoriaRepository).deleteById(1L);
    }

    @Test
    void testDetalleVentaService() {
        DetalleVenta detalle = new DetalleVenta();
        detalle.setId(1L);
        when(detalleVentaRepository.findById(1L)).thenReturn(Optional.of(detalle));
        when(detalleVentaRepository.findAll()).thenReturn(List.of(detalle));
        when(detalleVentaRepository.save(detalle)).thenReturn(detalle);
        when(detalleVentaRepository.findByVentaId(1L)).thenReturn(List.of(detalle));

        assertEquals(detalle, detalleVentaService.findById(1L));
        assertEquals(1, detalleVentaService.findAll().size());
        assertEquals(detalle, detalleVentaService.save(detalle));
        assertEquals(1, detalleVentaService.findByVentaId(1L).size());
        detalleVentaService.deleteById(1L);
        verify(detalleVentaRepository).deleteById(1L);
    }

    @Test
    void testInventarioService() {
        Inventario inventario = new Inventario();
        inventario.setId(1L);
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.findAll()).thenReturn(List.of(inventario));
        when(inventarioRepository.save(inventario)).thenReturn(inventario);
        when(inventarioRepository.findByProductoId(1L)).thenReturn(List.of(inventario));

        assertEquals(inventario, inventarioService.findById(1L));
        assertEquals(1, inventarioService.findAll().size());
        assertEquals(inventario, inventarioService.save(inventario));
        assertEquals(1, inventarioService.findByProductoId(1L).size());
        inventarioService.deleteById(1L);
        verify(inventarioRepository).deleteById(1L);
    }

    @Test
    void testProductoService() {
        Producto producto = new Producto();
        producto.setId(1L);
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.findAll()).thenReturn(List.of(producto));
        when(productoRepository.save(producto)).thenReturn(producto);
        when(productoRepository.findByCategoriaId(1L)).thenReturn(List.of(producto));

        assertEquals(producto, productoService.findById(1L));
        assertEquals(1, productoService.findAll().size());
        assertEquals(producto, productoService.save(producto));
        assertEquals(1, productoService.findByCategoriaId(1L).size());
        productoService.deleteById(1L);
        verify(productoRepository).deleteById(1L);
    }

    @Test
    void testRolService() {
        Rol rol = new Rol("ROLE_CLIENTE");
        when(rolRepository.findByNombre("ROLE_CLIENTE")).thenReturn(Optional.of(rol));

        Optional<Rol> resultado = rolService.findByNombre("ROLE_CLIENTE");

        assertTrue(resultado.isPresent());
        assertEquals("ROLE_CLIENTE", resultado.get().getNombre());
        verify(rolRepository).findByNombre("ROLE_CLIENTE");
    }
}
