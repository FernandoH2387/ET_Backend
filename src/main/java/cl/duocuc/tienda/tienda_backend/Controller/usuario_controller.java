package cl.duocuc.tienda.tienda_backend.Controller;

import cl.duocuc.tienda.tienda_backend.Model.rol_model;
import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import cl.duocuc.tienda.tienda_backend.Service.usuario_service;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@SecurityRequirement(name = "BearerAuth")
@Tag(name = "Usuarios (Admin)", description = "Administración de usuarios y roles (Solo ADMIN)")
public class usuario_controller {

    private final usuario_service usuarioService;

    @GetMapping
    @Operation(summary = "Listar todos los usuarios")
    public ResponseEntity<List<usuario_model>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @PutMapping("/{id}/rol")
    @Operation(summary = "Cambiar rol de un usuario", description = "Asigna ADMIN, VENDEDOR o CLIENTE")
    public ResponseEntity<?> cambiarRol(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            rol_model nuevoRol = rol_model.valueOf(body.get("rol").toUpperCase());
            return ResponseEntity.ok(usuarioService.cambiarRol(id, nuevoRol));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Rol inválido. Use ADMIN, VENDEDOR o CLIENTE"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            usuarioService.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Usuario eliminado correctamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}