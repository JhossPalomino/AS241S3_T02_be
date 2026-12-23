package pe.edu.vallegrande.SantaRita.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Data
//@Table(name = "category")
@Table(name = "category", schema = "JHOSS")
public class Category {
    
    @Id
    @Column(name = "id_category")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "category_name")
    private String categoria;

    @Column (name = "active")
    private String active;

}
