package com.minimarket.service.impl;

import com.minimarket.entity.Inventario;
import com.minimarket.entity.Producto;
import com.minimarket.repository.InventarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InventarioServiceImplTest {

    private static final Long INVENTARIO_ID = 1L;
    private static final Long PRODUCTO_ID = 3L;
    private static final String PRODUCTO_NOMBRE = "Aceite";
    private static final Double PRODUCTO_PRECIO = 2500.0;
    private static final String TIPO_ENTRADA = "Entrada";
    private static final Integer CANTIDAD_VALIDA = 20;
    private static final double DELTA = 0.001;

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioServiceImpl inventarioService;

    private Producto producto;
    private Inventario inventario;

    @BeforeEach
    void setUp() {
        producto = new Producto();
        producto.setId(PRODUCTO_ID);
        producto.setNombre(PRODUCTO_NOMBRE);
        producto.setPrecio(PRODUCTO_PRECIO);
        producto.setStock(20);

        inventario = new Inventario();
        inventario.setId(INVENTARIO_ID);
        inventario.setProducto(producto);
        inventario.setCantidad(CANTIDAD_VALIDA);
        inventario.setTipoMovimiento(TIPO_ENTRADA);
        inventario.setFechaMovimiento(new Date());
    }

    @Test
    void testEsMovimientoValido_RetornaTrueConDatosCompletos() {
        assertTrue(inventarioService.esMovimientoValido(inventario));
    }

    @Test
    void testEsMovimientoValido_RetornaFalseConTipoMovimientoNulo() {
        inventario.setTipoMovimiento(null);

        assertFalse(inventarioService.esMovimientoValido(inventario));
    }

    @Test
    void testEsMovimientoValido_RetornaFalseConTipoMovimientoVacio() {
        inventario.setTipoMovimiento("   ");

        assertFalse(inventarioService.esMovimientoValido(inventario));
    }

    @Test
    void testEsMovimientoValido_RetornaFalseConCantidadNula() {
        inventario.setCantidad(null);

        assertFalse(inventarioService.esMovimientoValido(inventario));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -50})
    void testEsMovimientoValido_RetornaFalseConCantidadNoPositiva(int cantidad) {
        inventario.setCantidad(cantidad);

        assertFalse(inventarioService.esMovimientoValido(inventario));
    }

    @Test
    void testRegistrarMovimiento_GuardaCuandoEsValido() {
        when(inventarioRepository.save(inventario)).thenReturn(inventario);

        Inventario resultado = inventarioService.registrarMovimiento(inventario);

        assertNotNull(resultado);
        assertEquals(TIPO_ENTRADA, resultado.getTipoMovimiento());
        assertEquals(CANTIDAD_VALIDA, resultado.getCantidad());
        verify(inventarioRepository).save(inventario);
    }

    @Test
    void testRegistrarMovimiento_LanzaExcepcionCuandoEsInvalido() {
        inventario.setTipoMovimiento(null);

        assertThrows(IllegalArgumentException.class, () -> inventarioService.registrarMovimiento(inventario));

        verify(inventarioRepository, never()).save(any(Inventario.class));
    }

    @Test
    void testRelacionProductoInventario_ProductoAsociadoEsCorrecto() {
        assertEquals(PRODUCTO_NOMBRE, inventario.getProducto().getNombre());
        assertEquals(PRODUCTO_ID, inventario.getProducto().getId());
        assertEquals(PRODUCTO_PRECIO, inventario.getProducto().getPrecio(), DELTA);
    }

    @Test
    void testFindByProductoId_RetornaMovimientosDelProducto() {
        when(inventarioRepository.findByProductoId(PRODUCTO_ID)).thenReturn(List.of(inventario));

        List<Inventario> resultado = inventarioService.findByProductoId(PRODUCTO_ID);

        assertEquals(1, resultado.size());
        assertEquals(PRODUCTO_NOMBRE, resultado.get(0).getProducto().getNombre());
        verify(inventarioRepository).findByProductoId(PRODUCTO_ID);
    }
}
