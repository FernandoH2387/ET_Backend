package cl.duocuc.tienda.tienda_backend.Service;

import cl.duocuc.tienda.tienda_backend.DTO.producto_request;
import cl.duocuc.tienda.tienda_backend.Model.categoria_model;
import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import cl.duocuc.tienda.tienda_backend.Repository.categoria_repository;
import cl.duocuc.tienda.tienda_backend.Repository.producto_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class producto_service {

    private final producto_repository productoRepository;
    private final categoria_repository categoriaRepository;

    public List<producto_model> listarTodos() {
        return productoRepository.findAll();
    }

    public producto_model obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    public List<producto_model> buscarPorCategoria(String nombreCategoria) {
        return productoRepository.findByCategoriaNombre(nombreCategoria);
    }

    public List<producto_model> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public producto_model crear(producto_request request) {
        categoria_model categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + request.getCategoriaId()));

        producto_model producto = new producto_model();
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setImagen(request.getImagen());
        producto.setCategoria(categoria);

        return productoRepository.save(producto);
    }

    public producto_model actualizar(Long id, producto_request request) {
        producto_model existente = obtenerPorId(id);
        categoria_model categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + request.getCategoriaId()));

        existente.setNombre(request.getNombre());
        existente.setDescripcion(request.getDescripcion());
        existente.setPrecio(request.getPrecio());
        existente.setStock(request.getStock());
        existente.setImagen(request.getImagen());
        existente.setCategoria(categoria);

        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        producto_model existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }
}