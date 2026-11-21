package cl.duocuc.tienda.tienda_backend.Repository;

import cl.duocuc.tienda.tienda_backend.Model.boleta_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface boleta_repository extends JpaRepository<boleta_model, Long> {
    List<boleta_model> findByUsuarioIdOrderByFechaDesc(Long usuarioId);
    List<boleta_model> findAllByOrderByFechaDesc();
}