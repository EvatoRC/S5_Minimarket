package com.minimarket.service.impl;

import com.minimarket.entity.Carrito;
import com.minimarket.entity.Producto;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.CarritoRepository;
import com.minimarket.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CarritoServiceImplTest {

    private static final Long PRODUCTO_ID = 1L;
    private static final Long PRODUCTO_INEXISTENTE_ID = 99L;
    private static final String PRODUCTO_NOMBRE = "Pan";
    private static final Double PRODUCTO_PRECIO = 150.0;
    private static final Integer STOCK_DISPONIBLE = 10;
    private static final String USUARIO_USERNAME = "comprador";
    private static final double DELTA = 0.001;

    @Mock
    private CarritoRepository carritoRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private CarritoServiceImpl carritoService;

    private Usuario usuario;
    private Producto producto;
    private Carrito carrito;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername(USUARIO_USERNAME);

        producto = new Producto();
        producto.setId(PRODUCTO_ID);
        producto.setNombre(PRODUCTO_NOMBRE);
        producto.setPrecio(PRODUCTO_PRECIO);
        producto.setStock(STOCK_DISPONIBLE);

        carrito = new Carrito();
        carrito.setId(1L);
        carrito.setUsuario(usuario);
        carrito.setProducto(producto);
        carrito.setCantidad(5);
    }

    @Test
    void testAgregarProducto_AgregaCuandoHayStockSuficiente() {
        when(productoRepository.findById(PRODUCTO_ID)).thenReturn(Optional.of(producto));
        when(carritoRepository.save(carrito)).thenReturn(carrito);

        Carrito resultado = carritoService.agregarProducto(carrito);

        assertNotNull(resultado);
        assertEquals(Integer.valueOf(5), resultado.getCantidad());
        verify(productoRepository).findById(PRODUCTO_ID);
        verify(carritoRepository).save(carrito);
        verifyNoMoreInteractions(productoRepository, carritoRepository);
    }

    @Test
    void testAgregarProducto_LanzaExcepcionCuandoStockInsuficiente() {
        carrito.setCantidad(20);
        when(productoRepository.findById(PRODUCTO_ID)).thenReturn(Optional.of(producto));

        assertThrows(IllegalStateException.class, () -> carritoService.agregarProducto(carrito));

        verify(productoRepository).findById(PRODUCTO_ID);
        verify(carritoRepository, never()).save(any(Carrito.class));
    }

    @ParameterizedTest
    @CsvSource({"10, 11", "10, 50", "1, 2"})
    void testAgregarProducto_LanzaExcepcionEnDistintasCombinacionesSinStock(int stock, int cantidad) {
        producto.setStock(stock);
        carrito.setCantidad(cantidad);
        when(productoRepository.findById(PRODUCTO_ID)).thenReturn(Optional.of(producto));

        assertThrows(IllegalStateException.class, () -> carritoService.agregarProducto(carrito));

        verify(carritoRepository, never()).save(any(Carrito.class));
    }

    @Test
    void testAgregarProducto_StockCeroEsInsuficiente() {
        producto.setStock(0);
        carrito.setCantidad(1);
        when(productoRepository.findById(PRODUCTO_ID)).thenReturn(Optional.of(producto));

        assertThrows(IllegalStateException.class, () -> carritoService.agregarProducto(carrito));

        verify(carritoRepository, never()).save(any(Carrito.class));
    }

    @Test
    void testAgregarProducto_LanzaExcepcionCuandoProductoNoExiste() {
        producto.setId(PRODUCTO_INEXISTENTE_ID);
        carrito.setProducto(producto);
        when(productoRepository.findById(PRODUCTO_INEXISTENTE_ID)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> carritoService.agregarProducto(carrito));

        verify(productoRepository).findById(PRODUCTO_INEXISTENTE_ID);
        verify(carritoRepository, never()).save(any(Carrito.class));
    }

    @Test
    void testAgregarProducto_LanzaExcepcionCuandoCantidadEsInvalida() {
        carrito.setCantidad(0);

        assertThrows(IllegalArgumentException.class, () -> carritoService.agregarProducto(carrito));

        verify(productoRepository, never()).findById(any());
        verify(carritoRepository, never()).save(any(Carrito.class));
    }

    @Test
    void testAgregarProducto_RelacionProductoUsuarioEsCorrecta() {
        when(productoRepository.findById(PRODUCTO_ID)).thenReturn(Optional.of(producto));
        when(carritoRepository.save(carrito)).thenReturn(carrito);

        Carrito resultado = carritoService.agregarProducto(carrito);

        assertEquals(USUARIO_USERNAME, resultado.getUsuario().getUsername());
        assertEquals(PRODUCTO_NOMBRE, resultado.getProducto().getNombre());
        assertEquals(PRODUCTO_PRECIO, resultado.getProducto().getPrecio(), DELTA);
        verify(carritoRepository).save(carrito);
    }

    @Test
    void testFindByUsuarioId_RetornaCarritosDelUsuario() {
        when(carritoRepository.findByUsuarioId(1L)).thenReturn(java.util.List.of(carrito));

        var resultado = carritoService.findByUsuarioId(1L);

        assertEquals(1, resultado.size());
        assertEquals(USUARIO_USERNAME, resultado.get(0).getUsuario().getUsername());
        verify(carritoRepository).findByUsuarioId(1L);
    }
}
