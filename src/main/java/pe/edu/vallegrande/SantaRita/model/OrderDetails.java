package pe.edu.vallegrande.SantaRita.model;

import lombok.Data;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Data
@Table(name = "order_details", schema = "JHOSS")
//@Table(name = "order_details")
public class OrderDetails {
    
    @Id
    @Column(name = "id_details")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "id_order", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn (name = "id_product", nullable = false)
    private Product product;

    @Column (name = "quantity")
    private Long cantidad;

    @Column (name = "subtotal")
    private BigDecimal subtotal;

    @Column (name = "active")
    private String active;
    

}

