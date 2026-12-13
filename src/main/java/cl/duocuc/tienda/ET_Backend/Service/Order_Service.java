package cl.duocuc.tienda.ET_Backend.Service;

import cl.duocuc.tienda.ET_Backend.DTO.OrderItemRequest_DTO;
import cl.duocuc.tienda.ET_Backend.DTO.OrderRequest_DTO;
import cl.duocuc.tienda.ET_Backend.Model.OrderItem_Model;
import cl.duocuc.tienda.ET_Backend.Model.Order_Model;
import cl.duocuc.tienda.ET_Backend.Model.Product_Model;
import cl.duocuc.tienda.ET_Backend.Repository.Order_Repository;
import cl.duocuc.tienda.ET_Backend.Repository.Product_Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class Order_Service {

    private final Order_Repository orderRepository;
    private final Product_Repository productRepository;

    public Order_Service(Order_Repository orderRepository, Product_Repository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public List<Order_Model> findAll(String email) {
        if (email != null && !email.isBlank()) {
            return orderRepository.findByCustomerEmailIgnoreCase(email);
        }
        return orderRepository.findAll();
    }

    public Order_Model findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con id: " + id));
    }

    @Transactional
    public Order_Model createOrder(OrderRequest_DTO request) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("La orden debe contener al menos un producto");
        }

        Order_Model order = new Order_Model();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());

        int total = 0;

        for (OrderItemRequest_DTO itemReq : request.getItems()) {
            if (itemReq.getProductId() == null) {
                throw new IllegalArgumentException("El productId no puede ser nulo en la orden");
            }

            if (itemReq.getQuantity() == null || itemReq.getQuantity() <= 0) {
                throw new RuntimeException("Cantidad inválida para el producto id: " + itemReq.getProductId());
            }

            Product_Model product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + itemReq.getProductId()));

            if (product.getStock() < itemReq.getQuantity()) {
                throw new RuntimeException("Stock insuficiente para: " + product.getName());
            }

            product.setStock(product.getStock() - itemReq.getQuantity());
            productRepository.save(product);

            OrderItem_Model orderItem = new OrderItem_Model();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            order.addItem(orderItem);

            total += product.getPrice() * itemReq.getQuantity();
        }

        order.setTotal(total);
        return orderRepository.save(order);
    }
}