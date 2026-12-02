
package cl.milsabores.backend.service;

import cl.milsabores.backend.dto.CompraRequest;
import cl.milsabores.backend.dto.DetalleCompraRequest;
import cl.milsabores.backend.entity.*;
import cl.milsabores.backend.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final DetalleBoletaRepository detalleRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public BoletaService(
            BoletaRepository boletaRepository,
            DetalleBoletaRepository detalleRepository,
            ProductoRepository productoRepository,
            UsuarioRepository usuarioRepository) {

        this.boletaRepository = boletaRepository;
        this.detalleRepository = detalleRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Boleta> listar() {
        return boletaRepository.findAll();
    }

    public Boleta buscarPorId(Long id) {
        return boletaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Boleta no encontrada"));
    }

    public List<DetalleBoleta> listarDetalle(Long id) {
        buscarPorId(id);
        return detalleRepository.findByBoletaId(id);
    }

    @Transactional
    public Boleta comprar(String email, CompraRequest request) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"));

        if (!Boolean.TRUE.equals(usuario.getActivo())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Usuario inactivo");
        }

        // Validar cupon de descuento
        String cupon = request.getCupon();

        boolean aplicarDescuento = false;

        if (cupon != null && !cupon.isBlank()) {

            cupon = cupon.trim();

            if (!"FELICES50".equalsIgnoreCase(cupon)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Cupon de descuento invalido");
            }

            cupon = "FELICES50";
            aplicarDescuento = true;

        } else {
            cupon = null;
        }

        Boleta boleta = new Boleta();

        boleta.setUsuario(usuario);
        boleta.setTotal(BigDecimal.ZERO);
        boleta.setSubtotal(BigDecimal.ZERO);
        boleta.setDescuento(BigDecimal.ZERO);
        boleta.setEstado("PENDIENTE");
        boleta.setCupon(cupon);

        boleta = boletaRepository.save(boleta);

        BigDecimal totalCompra = BigDecimal.ZERO;

        for (DetalleCompraRequest item : request.getProductos()) {

            Producto producto = productoRepository
                    .buscarParaCompra(item.getCodigoProducto())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Producto no encontrado"));

            Integer cantidad = item.getCantidad();

            if (cantidad == null || cantidad < 1) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Cantidad invalida");
            }

            if (producto.getStock() == null ||
                    producto.getStock() < cantidad) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Stock insuficiente para "
                                + producto.getNombre());
            }

            BigDecimal subtotal = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(cantidad));

            DetalleBoleta detalle = new DetalleBoleta();

            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setSubtotal(subtotal);

            detalleRepository.save(detalle);

            producto.setStock(producto.getStock() - cantidad);

            productoRepository.save(producto);

            totalCompra = totalCompra.add(subtotal);
        }

        // Calcular descuento del 10%
        BigDecimal descuento = BigDecimal.ZERO;

        if (aplicarDescuento) {

            descuento = totalCompra
                    .multiply(new BigDecimal("0.10"))
                    .setScale(0, RoundingMode.HALF_UP);
        }

        BigDecimal totalFinal = totalCompra.subtract(descuento);

        boleta.setSubtotal(totalCompra);
        boleta.setDescuento(descuento);
        boleta.setTotal(totalFinal);

        return boletaRepository.save(boleta);
    }

    @Transactional
    public Boleta actualizarEstado(Long id, String estado) {

        List<String> estadosPermitidos = List.of(
                "PENDIENTE",
                "EN_PREPARACION",
                "ENVIADO",
                "ENTREGADO"
        );

        if (estado == null || !estadosPermitidos.contains(estado)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Estado de boleta invalido");
        }

        Boleta boleta = buscarPorId(id);

        boleta.setEstado(estado);

        return boletaRepository.save(boleta);
    }
}
