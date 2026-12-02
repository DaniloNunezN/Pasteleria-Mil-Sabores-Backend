
package cl.milsabores.backend.service;

import cl.milsabores.backend.dto.CompraRequest;
import cl.milsabores.backend.dto.DetalleCompraRequest;
import cl.milsabores.backend.entity.*;
import cl.milsabores.backend.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BoletaServiceTest {

    private BoletaRepository boletaRepository;
    private DetalleBoletaRepository detalleRepository;
    private ProductoRepository productoRepository;
    private UsuarioRepository usuarioRepository;

    private BoletaService boletaService;

    private Producto producto;
    private Usuario usuario;

    @BeforeEach
    void configurar() {

        boletaRepository = mock(BoletaRepository.class);
        detalleRepository = mock(DetalleBoletaRepository.class);
        productoRepository = mock(ProductoRepository.class);
        usuarioRepository = mock(UsuarioRepository.class);

        boletaService = new BoletaService(
                boletaRepository,
                detalleRepository,
                productoRepository,
                usuarioRepository
        );

        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Cliente Prueba");
        usuario.setEmail("cliente@milsabores.cl");
        usuario.setActivo(true);

        producto = new Producto();
        producto.setCodigo("PI001");
        producto.setNombre("Mousse de Chocolate");
        producto.setPrecio(new BigDecimal("5000"));
        producto.setStock(10);

        when(usuarioRepository.findByEmail(
                "cliente@milsabores.cl"))
                .thenReturn(Optional.of(usuario));

        when(productoRepository.buscarParaCompra("PI001"))
                .thenReturn(Optional.of(producto));

        when(boletaRepository.save(any(Boleta.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    private CompraRequest crearCompra(int cantidad) {

        DetalleCompraRequest detalle = new DetalleCompraRequest();

        detalle.setCodigoProducto("PI001");
        detalle.setCantidad(cantidad);

        CompraRequest compra = new CompraRequest();

        compra.setProductos(List.of(detalle));

        return compra;
    }

    @Test
    void calcularTotalCorrectamente() {

        Boleta resultado = boletaService.comprar(
                "cliente@milsabores.cl",
                crearCompra(2)
        );

        assertEquals(
                0,
                new BigDecimal("10000")
                        .compareTo(resultado.getTotal())
        );

        assertEquals("PENDIENTE", resultado.getEstado());

        verify(detalleRepository)
                .save(any(DetalleBoleta.class));
    }

    @Test
    void descontarStockCorrectamente() {

        boletaService.comprar(
                "cliente@milsabores.cl",
                crearCompra(3)
        );

        assertEquals(7, producto.getStock());

        verify(productoRepository).save(producto);
    }

    @Test
    void rechazarCompraConStockInsuficiente() {

        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> boletaService.comprar(
                        "cliente@milsabores.cl",
                        crearCompra(100)
                )
        );

        assertEquals(400, error.getStatusCode().value());
        assertEquals(10, producto.getStock());

        verify(productoRepository, never())
                .save(any(Producto.class));

        verify(detalleRepository, never())
                .save(any(DetalleBoleta.class));
    }

    @Test
    void rechazarCantidadInvalida() {

        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> boletaService.comprar(
                        "cliente@milsabores.cl",
                        crearCompra(0)
                )
        );

        assertEquals(400, error.getStatusCode().value());
        assertEquals(10, producto.getStock());
    }

    @Test
    void actualizarEstadoCorrectamente() {

        Boleta boleta = new Boleta();

        boleta.setId(1L);
        boleta.setEstado("PENDIENTE");

        when(boletaRepository.findById(1L))
                .thenReturn(Optional.of(boleta));

        Boleta resultado = boletaService.actualizarEstado(
                1L,
                "ENTREGADO"
        );

        assertEquals("ENTREGADO", resultado.getEstado());

        verify(boletaRepository).save(boleta);
    }

    @Test
    void rechazarEstadoInvalido() {

        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> boletaService.actualizarEstado(
                        1L,
                        "ESTADO_INCORRECTO"
                )
        );

        assertEquals(400, error.getStatusCode().value());

        verify(boletaRepository, never())
                .save(any(Boleta.class));
    }


    @Test
    void aplicarCuponCorrectamente() {

        CompraRequest compra = crearCompra(2);

        compra.setCupon("FELICES50");

        Boleta resultado = boletaService.comprar(
                "cliente@milsabores.cl",
                compra
        );

        assertEquals(
                0,
                new BigDecimal("10000")
                        .compareTo(resultado.getSubtotal())
        );

        assertEquals(
                0,
                new BigDecimal("1000")
                        .compareTo(resultado.getDescuento())
        );

        assertEquals(
                0,
                new BigDecimal("9000")
                        .compareTo(resultado.getTotal())
        );

        assertEquals("FELICES50", resultado.getCupon());
        assertEquals(8, producto.getStock());
    }

    @Test
    void rechazarCuponInvalido() {

        CompraRequest compra = crearCompra(2);

        compra.setCupon("CUPON_INVALIDO");

        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> boletaService.comprar(
                        "cliente@milsabores.cl",
                        compra
                )
        );

        assertEquals(400, error.getStatusCode().value());
        assertEquals(10, producto.getStock());

        verify(boletaRepository, never())
                .save(any(Boleta.class));

        verify(productoRepository, never())
                .save(any(Producto.class));

        verify(detalleRepository, never())
                .save(any(DetalleBoleta.class));
    }


}
