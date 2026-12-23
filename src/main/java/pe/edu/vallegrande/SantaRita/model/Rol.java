package pe.edu.vallegrande.SantaRita.model;

import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
//@Table(name = "worker")
@Table(name = "rol", schema = "FABRIZIO")
public class Rol {

    @Id
    @Column(name = "id_rol")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "name")
    private String nombre;

    @Column (name = "description")
    private String descripcion;

    @Column(name = "active")
    private String active;

}
