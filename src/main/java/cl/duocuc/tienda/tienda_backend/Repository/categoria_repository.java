package cl.duocuc.tienda.tienda_backend.Repository;

import cl.duocuc.tienda.tienda_backend.Model.categoria_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface categoria_repository extends JpaRepository<categoria_model, Long> {
    Optional<categoria_model> findByNombre(String nombre);
}