package pe.edu.vallegrande.SantaRita.dto;
import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class PurchaseRequest {
    private Long id_supplier;
    private List<ProductRequest> products;
    private String document_type;
    private String document_number;

    @Data 
    public static class ProductRequest {
        private Long id_product;
        private Long quantity;
        private BigDecimal unit_price;
    }
}
