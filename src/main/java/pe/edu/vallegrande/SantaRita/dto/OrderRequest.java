package pe.edu.vallegrande.SantaRita.dto;
import java.util.List;

import lombok.Data;

@Data
public class OrderRequest {
    
    private Long id_user;
    private List<ProductRequest> products;
    private String payment_method;

    @Data 
    public static class ProductRequest {
        private Long id_product;
        private Long quantity;
    }
}
