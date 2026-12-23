package pe.edu.vallegrande.SantaRita.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PurchaseResponse {
    private Long id_purchase;
    private SupplierDto supplier;
    private LocalDate purchase_date;
    private String document_type;
    private String document_number;
    private String active;
    private BigDecimal total;
    private List<ProductDetailDto> products;

    @Data
    public static class SupplierDto {
        private Long id_supplier;
        private String name;
        private String ruc;
        private String contact_email;
    }

    @Data
    public static class ProductDetailDto {
        private Long id_product;
        private String product_name;
        private String description;
        private BigDecimal price;
        private Integer quantity;
        private BigDecimal subtotal;
    }

}
