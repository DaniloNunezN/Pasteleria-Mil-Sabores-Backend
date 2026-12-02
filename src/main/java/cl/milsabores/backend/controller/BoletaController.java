
package cl.milsabores.backend.controller;

import cl.milsabores.backend.dto.CompraRequest;
import cl.milsabores.backend.entity.Boleta;
import cl.milsabores.backend.entity.DetalleBoleta;
import cl.milsabores.backend.service.BoletaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final BoletaService boletaService;

    public BoletaController(BoletaService boletaService) {
        this.boletaService = boletaService;
    }

    @GetMapping
    public List<Boleta> listar() {
        return boletaService.listar();
    }

    @GetMapping("/{id}")
    public Boleta buscar(@PathVariable Long id) {
        return boletaService.buscarPorId(id);
    }

    @GetMapping("/{id}/detalles")
    public List<DetalleBoleta> listarDetalles(
            @PathVariable Long id) {

        return boletaService.listarDetalle(id);
    }

    @PostMapping("/comprar")
    @ResponseStatus(HttpStatus.CREATED)
    public Boleta comprar(
            @Valid @RequestBody CompraRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        return boletaService.comprar(email, request);
    }
    


    @PutMapping("/{id}/estado")
    public Boleta actualizarEstado(
            @PathVariable Long id,
            @RequestBody java.util.Map<String, String> request) {

        return boletaService.actualizarEstado(
                id,
                request.get("estado")
        );
    }

}
