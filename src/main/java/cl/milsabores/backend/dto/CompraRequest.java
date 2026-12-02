
package cl.milsabores.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CompraRequest {

    @NotEmpty
    @Valid
    private List<@NotNull DetalleCompraRequest> productos;

    public List<DetalleCompraRequest> getProductos() {
        return productos;
    }

    public void setProductos(List<DetalleCompraRequest> productos) {
        this.productos = productos;
    }



private String cupon;

public String getCupon() {
    return cupon;
}

public void setCupon(String cupon) {
    this.cupon = cupon;
}

}
