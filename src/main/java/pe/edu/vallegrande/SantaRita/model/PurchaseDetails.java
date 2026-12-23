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
@Table(name = "purchase_detail", schema = "FABRIZIO")
//@Table(name = "purchase_detail")
public class PurchaseDetails {
    
    @Id
    @Column(name = "id_detail")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "id_purchase", nullable = false)
    private Purchase purchase;

    @ManyToOne
    @JoinColumn (name = "id_product", nullable = false)
    private Product product;

    @Column (name = "quantity")
    private Long cantidad;

    @Column (name = "unit_price")
    private BigDecimal precio_unitario;

    @Column (name = "subtotal")
    private BigDecimal subtotal;

}

