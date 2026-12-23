package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByActive(String active); // Devuelve sólo los productos activos
}