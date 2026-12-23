package pe.edu.vallegrande.SantaRita.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Data
//@Table(name = "product")
@Table(name = "product", schema = "JHOSS")
public class Product {

    @Id
    @Column(name = "id_product")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String nombre;

    @Column(name = "id_category")
    private Long idCategory;

    @Column(name = "description")
    private String descripcion;

    @Column(name = "price")
    private BigDecimal precio;

    @Column(name = "stock")
    private BigInteger stock;

    @Column(name = "expiration_date")
    private LocalDate vencimiento;

    @Column(name = "active")
    private String active;
    
}