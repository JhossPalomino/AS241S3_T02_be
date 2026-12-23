package pe.edu.vallegrande.SantaRita.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.vallegrande.SantaRita.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByActive(String active); 
}
