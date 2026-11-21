package cl.duocuc.tienda.tienda_backend.Repository;

import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface usuario_repository extends JpaRepository<usuario_model, Long> {
    Optional<usuario_model> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}