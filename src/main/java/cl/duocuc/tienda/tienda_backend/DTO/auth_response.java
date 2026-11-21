package cl.duocuc.tienda.tienda_backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class auth_response {
    private String token;
    private Long id;
    private String nombre;
    private String correo;
    private String rol;
}