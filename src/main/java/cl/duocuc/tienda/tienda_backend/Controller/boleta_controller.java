package cl.duocuc.tienda.tienda_backend.Controller;

import cl.duocuc.tienda.tienda_backend.DTO.boleta_request;
import cl.duocuc.tienda.tienda_backend.Model.boleta_model;
import cl.duocuc.tienda.tienda_backend.Service.boleta_service;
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
@RequestMapping("/api/v1/boletas")
@RequiredArgsConstructor
@Tag(name = "Boletas y Ventas", description = "Emisión de boletas de compra y consulta de historial")
public class boleta_controller {

    private final boleta_service boletaService;

    @PostMapping
    @Operation(summary = "Emitir boleta de compra", description = "Registra la venta, valida/descuenta stock y calcula totales")
    public ResponseEntity<?> crearBoleta(@Valid @RequestBody boleta_request request) {
        try {
            boleta_model boleta = boletaService.generarBoleta(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(boleta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Listar todas las boletas", description = "Solo roles ADMIN y VENDEDOR")
    public ResponseEntity<List<boleta_model>> listarTodas() {
        return ResponseEntity.ok(boletaService.listarTodas());
    }

    @GetMapping("/{id}")
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Obtener boleta por ID")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(boletaService.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    @SecurityRequirement(name = "BearerAuth")
    @Operation(summary = "Listar boletas de un usuario", description = "Historial de compras de un cliente específico")
    public ResponseEntity<List<boleta_model>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(boletaService.listarPorUsuario(usuarioId));
    }
}