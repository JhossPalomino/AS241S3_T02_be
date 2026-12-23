package pe.edu.vallegrande.SantaRita.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Data
@Table(name = "purchase", schema = "JHOSS")
//@Table(name = "purchase")
public class Purchase {

    @Id
    @Column(name = "id_purchase")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "id_supplier", nullable = false)
    private Supplier supplier;

    @Column(name = "purchase_date")
    private LocalDate fecha_compra;

    @Column(name = "document_type")
    private String tipo_documento;

    @Column(name = "document_number")
    private String numero_documento;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "active")
    private String active;

    @OneToMany(mappedBy = "purchase", cascade = CascadeType.ALL)
    private List<PurchaseDetails> purchaseDetails;
    
}