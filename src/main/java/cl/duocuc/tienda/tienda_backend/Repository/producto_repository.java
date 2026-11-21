package cl.duocuc.tienda.tienda_backend.Repository;

import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface producto_repository extends JpaRepository<producto_model, Long> {
    List<producto_model> findByCategoriaNombre(String nombreCategoria);
    List<producto_model> findByNombreContainingIgnoreCase(String nombre);
}