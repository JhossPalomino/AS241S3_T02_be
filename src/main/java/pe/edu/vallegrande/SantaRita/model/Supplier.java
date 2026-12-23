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
//@Table(name = "supplier")
@Table(name = "supplier", schema = "FABRIZIO")
public class Supplier {

    @Id
    @Column(name = "id_supplier")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "name")
    private String name;

    @Column (name = "ruc")
    private String ruc;

    @Column (name = "contact_email")
    private String contact_email;

    @Column (name = "phone_number")
    private String telefono;

    @Column (name = "address")
    private String direccion;

    @Column (name = "active")
    private String active;

}
