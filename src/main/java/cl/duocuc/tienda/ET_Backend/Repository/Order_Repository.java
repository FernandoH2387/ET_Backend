package cl.duocuc.tienda.ET_Backend.Repository;

import cl.duocuc.tienda.ET_Backend.Model.Order_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface Order_Repository extends JpaRepository<Order_Model, Long> {
    List<Order_Model> findByCustomerEmailIgnoreCase(String customerEmail);
}