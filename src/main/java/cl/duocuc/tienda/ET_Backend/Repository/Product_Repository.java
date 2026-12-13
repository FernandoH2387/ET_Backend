package cl.duocuc.tienda.ET_Backend.Repository;

import cl.duocuc.tienda.ET_Backend.Model.Product_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface Product_Repository extends JpaRepository<Product_Model, Long> {
    List<Product_Model> findByCategoryIgnoreCase(String category);
}