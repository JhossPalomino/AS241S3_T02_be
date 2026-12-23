package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActive(String active); // Devuelve sólo los productos segun activo
    List<Product> findByIdCategory(Long idCategory);
}