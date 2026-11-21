package cl.duocuc.tienda.tienda_backend.Service;

import cl.duocuc.tienda.tienda_backend.Model.categoria_model;
import cl.duocuc.tienda.tienda_backend.Repository.categoria_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class categoria_service {

    private final categoria_repository categoriaRepository;

    public List<categoria_model> listarTodas() {
        return categoriaRepository.findAll();
    }

    public categoria_model obtenerPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
    }

    public categoria_model crear(categoria_model categoria) {
        return categoriaRepository.save(categoria);
    }

    public categoria_model actualizar(Long id, categoria_model datos) {
        categoria_model existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        return categoriaRepository.save(existente);
    }

    public void eliminar(Long id) {
        categoria_model existente = obtenerPorId(id);
        categoriaRepository.delete(existente);
    }
}