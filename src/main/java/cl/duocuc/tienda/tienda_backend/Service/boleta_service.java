package cl.duocuc.tienda.tienda_backend.Service;

import cl.duocuc.tienda.tienda_backend.DTO.boleta_request;
import cl.duocuc.tienda.tienda_backend.DTO.detalleboleta_request;
import cl.duocuc.tienda.tienda_backend.Model.boleta_model;
import cl.duocuc.tienda.tienda_backend.Model.detalleboleta_model;
import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import cl.duocuc.tienda.tienda_backend.Repository.boleta_repository;
import cl.duocuc.tienda.tienda_backend.Repository.producto_repository;
import cl.duocuc.tienda.tienda_backend.Repository.usuario_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class boleta_service {

    private final boleta_repository boletaRepository;
    private final producto_repository productoRepository;
    private final usuario_repository usuarioRepository;

    public List<boleta_model> listarTodas() {
        return boletaRepository.findAllByOrderByFechaDesc();
    }

    public boleta_model obtenerPorId(Long id) {
        return boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta no encontrada con ID: " + id));
    }

    public List<boleta_model> listarPorUsuario(Long usuarioId) {
        return boletaRepository.findByUsuarioIdOrderByFechaDesc(usuarioId);
    }

    @Transactional
    public boleta_model generarBoleta(boleta_request request) {
        boleta_model boleta = new boleta_model();
        boleta.setFecha(LocalDateTime.now());
        boleta.setEstado("COMPLETADA");

        if (request.getUsuarioId() != null) {
            usuario_model usuario = usuarioRepository.findById(request.getUsuarioId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + request.getUsuarioId()));
            boleta.setUsuario(usuario);
        }

        List<detalleboleta_model> detalles = new ArrayList<>();
        int totalBoleta = 0;

        for (detalleboleta_request item : request.getItems()) {
            producto_model producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + item.getProductoId()));

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre()
                        + " (Disponible: " + producto.getStock() + ")");
            }

            // Descontar stock
            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            // Crear línea de detalle
            detalleboleta_model detalle = new detalleboleta_model();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setSubtotal(producto.getPrecio() * item.getCantidad());

            detalles.add(detalle);
            totalBoleta += detalle.getSubtotal();
        }

        boleta.setDetalles(detalles);
        boleta.setTotal(totalBoleta);

        return boletaRepository.save(boleta);
    }
}