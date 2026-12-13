package cl.duocuc.tienda.ET_Backend.Controller;

import cl.duocuc.tienda.ET_Backend.Model.Product_Model;
import cl.duocuc.tienda.ET_Backend.Service.Product_Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class Product_Controller {

    private final Product_Service productService;

    public Product_Controller(Product_Service productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product_Model>> getAll(@RequestParam(required = false) String category) {
        return ResponseEntity.ok(productService.findAll(category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product_Model> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Product_Model> create(@RequestBody Product_Model product) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(product));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product_Model> update(@PathVariable Long id, @RequestBody Product_Model product) {
        return ResponseEntity.ok(productService.update(id, product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}