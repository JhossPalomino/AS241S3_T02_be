package pe.edu.vallegrande.SantaRita.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class OrderResponse {
    
    private Long id_order;
    private UserDto user;
    private LocalDate order_date;
    private String payment_method;
    private String status;
    private BigDecimal total;
    private String state;
    private List<ProductDetailDto> products;

    @Data
    public static class UserDto {
        private Long id_user;
        private String dni;
        private String names;
        private String last_names;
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
