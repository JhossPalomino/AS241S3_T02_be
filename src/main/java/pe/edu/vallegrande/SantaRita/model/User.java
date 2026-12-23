package pe.edu.vallegrande.SantaRita.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Data
//@Table(name = "usuario")
@Table(name = "usuario", schema = "FABRIZIO")
public class User {

    @Id
    @Column(name = "id_user")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "names")
    private String nombre;

    @Column(name = "last_names")
    private String apellido;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String telefono;

    @Column(name = "dni")
    private String dni;

    @Column(name = "registration_date")
    private LocalDate fecha;

    @Column(name = "document_type")
    private String tipoDocumento; // Correcto: camelCase

    @Column(name = "document_number")
    private String numeroDocumento; // Correcto: camelCase

    @Column(name = "active")
    private String active;

}
