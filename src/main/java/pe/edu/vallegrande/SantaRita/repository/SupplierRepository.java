package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByActive(String active); 
}