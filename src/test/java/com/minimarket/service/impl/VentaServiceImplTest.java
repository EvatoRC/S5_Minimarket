package com.minimarket.service.impl;

import com.minimarket.entity.DetalleVenta;
import com.minimarket.entity.Producto;
import com.minimarket.entity.Usuario;
import com.minimarket.entity.Venta;
import com.minimarket.repository.ProductoRepository;
import com.minimarket.repository.VentaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VentaServiceImplTest {

    @Mock
    private VentaRepository ventaRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private VentaServiceImpl ventaService;

    private Usuario usuario;
    private Producto producto;
    private Venta venta;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("juan");

        producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Arroz");
        producto.setPrecio(1000.0);
        producto.setStock(10);

        DetalleVenta detalle1 = new DetalleVenta();
        detalle1.setProducto(producto);
        detalle1.setCantidad(2);
        detalle1.setPrecio(1000.0);

        DetalleVenta detalle2 = new DetalleVenta();
        detalle2.setProducto(producto);
        detalle2.setCantidad(3);
        detalle2.setPrecio(500.0);

        List<DetalleVenta> detalles = new ArrayList<>();
        detalles.add(detalle1);
        detalles.add(detalle2);

        venta = new Venta();
        venta.setId(1L);
        venta.setUsuario(usuario);
        venta.setFecha(new Date());
        venta.setDetalles(detalles);
    }

    @Test
    void testCalcularTotal_SumaPreciosPorCantidad() {
        double total = ventaService.calcularTotal(venta);

        assertEquals(3500.0, total);
    }

    @Test
    void testCalcularTotal_SinDetallesRetornaCero() {
        Venta ventaVacia = new Venta();
        ventaVacia.setDetalles(new ArrayList<>());

        double total = ventaService.calcularTotal(ventaVacia);

        assertEquals(0.0, total);
    }

    @Test
    void testHayStockSuficiente_RetornaTrueCuandoStockAlcanza() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        boolean resultado = ventaService.hayStockSuficiente(1L, 5);

        assertTrue(resultado);
        verify(productoRepository).findById(1L);
    }

    @Test
    void testHayStockSuficiente_RetornaFalseCuandoStockInsuficiente() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        boolean resultado = ventaService.hayStockSuficiente(1L, 20);

        assertFalse(resultado);
        verify(productoRepository).findById(1L);
    }

    @Test
    void testHayStockSuficiente_LanzaExcepcionCuandoProductoNoExiste() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> ventaService.hayStockSuficiente(99L, 1));
        verify(productoRepository).findById(99L);
    }

    @Test
    void testFindByUsuarioId_RetornaVentasDelUsuario() {
        when(ventaRepository.findByUsuarioId(1L)).thenReturn(List.of(venta));

        List<Venta> resultado = ventaService.findByUsuarioId(1L);

        assertEquals(1, resultado.size());
        assertEquals("juan", resultado.get(0).getUsuario().getUsername());
        verify(ventaRepository).findByUsuarioId(1L);
    }

    @Test
    void testSave_GuardaVenta() {
        when(ventaRepository.save(venta)).thenReturn(venta);

        Venta resultado = ventaService.save(venta);

        assertNotNull(resultado);
        assertEquals(Long.valueOf(1L), resultado.getId());
        verify(ventaRepository).save(venta);
    }

    @Test
    void testFindById_RetornaNullCuandoNoExiste() {
        when(ventaRepository.findById(99L)).thenReturn(Optional.empty());

        Venta resultado = ventaService.findById(99L);

        assertNull(resultado);
        verify(ventaRepository).findById(99L);
    }
}
