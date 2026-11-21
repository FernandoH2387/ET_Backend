package cl.duocuc.tienda.tienda_backend.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class boleta_request {
    private Long usuarioId; // Opcional (null si compra como invitado)

    @NotEmpty(message = "La boleta debe contener al menos un producto")
    @Valid
    private List<detalleboleta_request> items;
}