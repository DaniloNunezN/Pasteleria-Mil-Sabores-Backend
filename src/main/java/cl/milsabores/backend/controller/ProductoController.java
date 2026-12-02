
package cl.milsabores.backend.controller;

import cl.milsabores.backend.entity.Producto;
import cl.milsabores.backend.service.ProductoService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    @GetMapping("/{codigo}")
    public Producto buscar(@PathVariable String codigo) {
        return productoService.buscarPorCodigo(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@RequestBody Producto producto) {
        return productoService.crear(producto);
    }

    @PutMapping("/{codigo}")
    public Producto actualizar(
            @PathVariable String codigo,
            @RequestBody Producto producto) {
        return productoService.actualizar(codigo, producto);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String codigo) {
        productoService.eliminar(codigo);
    }
}
