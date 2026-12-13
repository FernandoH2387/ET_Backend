package cl.duocuc.tienda.ET_Backend.Service;

import cl.duocuc.tienda.ET_Backend.Model.Product_Model;
import cl.duocuc.tienda.ET_Backend.Repository.Product_Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Product_Service {

    private final Product_Repository productRepository;

    public Product_Service(Product_Repository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product_Model> findAll(String category) {
        if (category != null && !category.isBlank() && !category.equalsIgnoreCase("ALL")) {
            return productRepository.findByCategoryIgnoreCase(category);
        }
        return productRepository.findAll();
    }

    public Product_Model findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    public Product_Model create(Product_Model product) {
        return productRepository.save(product);
    }

    public Product_Model update(Long id, Product_Model updated) {
        Product_Model existing = findById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setStock(updated.getStock());
        existing.setImageUrl(updated.getImageUrl());
        return productRepository.save(existing);
    }

    public void delete(Long id) {
        Product_Model existing = findById(id);
        productRepository.delete(existing);
    }
}