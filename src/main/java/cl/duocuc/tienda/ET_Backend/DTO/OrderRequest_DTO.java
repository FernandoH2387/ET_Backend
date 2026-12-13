package cl.duocuc.tienda.ET_Backend.DTO;

import java.util.List;

public class OrderRequest_DTO {
    private String customerName;
    private String customerEmail;
    private List<OrderItemRequest_DTO> items;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public List<OrderItemRequest_DTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest_DTO> items) {
        this.items = items;
    }
}