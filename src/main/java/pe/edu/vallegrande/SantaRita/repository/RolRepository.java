package pe.edu.vallegrande.SantaRita.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.edu.vallegrande.SantaRita.model.Rol;


public interface RolRepository extends JpaRepository<Rol, Long>{
    List<Rol> findByActive(String active);
}
