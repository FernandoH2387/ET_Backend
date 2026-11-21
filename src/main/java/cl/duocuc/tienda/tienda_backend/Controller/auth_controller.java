package cl.duocuc.tienda.tienda_backend.Controller;

import cl.duocuc.tienda.tienda_backend.DTO.auth_response;
import cl.duocuc.tienda.tienda_backend.DTO.login_request;
import cl.duocuc.tienda.tienda_backend.DTO.registro_request;
import cl.duocuc.tienda.tienda_backend.Service.auth_service;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Endpoints públicos para login y registro de usuarios con JWT")
public class auth_controller {

    private final auth_service authService;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Autentica al usuario y retorna el token JWT junto a su rol")
    public ResponseEntity<?> login(@Valid @RequestBody login_request request) {
        try {
            auth_response response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Credenciales inválidas"));
        }
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar nuevo cliente", description = "Crea una cuenta con rol CLIENTE y retorna el token JWT")
    public ResponseEntity<?> registrar(@Valid @RequestBody registro_request request) {
        try {
            auth_response response = authService.registrar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}