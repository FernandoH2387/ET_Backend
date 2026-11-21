package cl.duocuc.tienda.tienda_backend.Controller;

import cl.duocuc.tienda.tienda_backend.DTO.producto_request;
import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import cl.duocuc.tienda.tienda_backend.Service.producto_service;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Catálogo y administración de videojuegos retro")
public class producto_controller {

    private final producto_service productoService;

    @GetMapping
    @Operation(summary = "Listar productos", description = "Lista todos los productos o filtra por categoría/nombre (Público)")
    public ResponseEntity<List<producto_model>> listar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String buscar) {
        if (categoria != null && !categoria.isBlank()) {
            return ResponseEntity.ok(productoService.buscarPorCategoria(categoria));
        }
        if (buscar != null && !buscar.isBlank()) {
            return ResponseEntity.ok(productoService.buscarPorNombre(buscar));
        }
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(productoService.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Crear producto", description = "Solo rol ADMIN")
    public ResponseEntity<?> crear(@Valid @RequestBody producto_request request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crear(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Actualizar producto", description = "Solo rol ADMIN")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody producto_request request) {
        try {
            return ResponseEntity.ok(productoService.actualizar(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Eliminar producto", description = "Solo rol ADMIN")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            productoService.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Producto eliminado correctamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}