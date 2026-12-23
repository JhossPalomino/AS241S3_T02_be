package pe.edu.vallegrande.SantaRita.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;


import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
//@Table(name = "worker")
@Table(name = "worker", schema = "FABRIZIO")
public class Worker {
    
    @Id
    @Column(name = "id_worker")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn (name = "id_user", nullable = false)
    private User user;
    
    @ManyToOne
    @JoinColumn (name = "id_rol", nullable = false)
    private Rol rol;

    @Column(name = "username")
    private String nombreUsuario;

    @Column(name = "password")
    private String contraseña;

}
