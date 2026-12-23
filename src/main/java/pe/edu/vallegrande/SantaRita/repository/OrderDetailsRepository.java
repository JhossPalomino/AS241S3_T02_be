package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
    List<OrderDetails> findByActive(String active);
}
