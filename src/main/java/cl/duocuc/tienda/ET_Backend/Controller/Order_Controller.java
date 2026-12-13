package cl.duocuc.tienda.ET_Backend.Controller;

import cl.duocuc.tienda.ET_Backend.DTO.OrderRequest_DTO;
import cl.duocuc.tienda.ET_Backend.Model.Order_Model;
import cl.duocuc.tienda.ET_Backend.Service.Order_Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class Order_Controller {

    private final Order_Service orderService;

    public Order_Controller(Order_Service orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<Order_Model>> getAll(@RequestParam(required = false) String email) {
        return ResponseEntity.ok(orderService.findAll(email));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order_Model> getById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Order_Model> create(@RequestBody OrderRequest_DTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(request));
    }
}