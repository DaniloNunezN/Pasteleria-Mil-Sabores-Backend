
package cl.milsabores.backend.service;

import cl.milsabores.backend.entity.Producto;
import cl.milsabores.backend.entity.Categoria;
import cl.milsabores.backend.repository.ProductoRepository;
import cl.milsabores.backend.repository.CategoriaRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository) {

        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscarPorCodigo(String codigo) {
        return productoRepository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    private Categoria buscarCategoria(String nombre) {
        return categoriaRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Categoria no encontrada"));
    }

    public Producto crear(Producto producto) {

        if (productoRepository.existsById(producto.getCodigo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "El producto ya existe");
        }

        Categoria categoria = buscarCategoria(producto.getCategoria());

        producto.setCategoria(categoria.getNombre());
        producto.setCategoriaRelacion(categoria);

        return productoRepository.save(producto);
    }

    public Producto actualizar(String codigo, Producto producto) {

        Producto existente = buscarPorCodigo(codigo);
        Categoria categoria = buscarCategoria(producto.getCategoria());

        existente.setNombre(producto.getNombre());
        existente.setCategoria(categoria.getNombre());
        existente.setCategoriaRelacion(categoria);
        existente.setPrecio(producto.getPrecio());
        existente.setDescripcion(producto.getDescripcion());
        existente.setImagen(producto.getImagen());
        existente.setStock(producto.getStock());
        existente.setStockCritico(producto.getStockCritico());

        return productoRepository.save(existente);
    }

    public void eliminar(String codigo) {
        Producto producto = buscarPorCodigo(codigo);
        productoRepository.delete(producto);
    }
}
