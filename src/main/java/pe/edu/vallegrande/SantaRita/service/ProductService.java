package pe.edu.vallegrande.SantaRita.service;

import pe.edu.vallegrande.SantaRita.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    Product update(Product product);

    public void deleteById(Long id);

    public void restoreById(Long id);

    List<Product> findByActive(String active);
    
    List<Product> findByIdCategory(Long idCategory);

    byte[] generateJasperPdfReport() throws Exception;
}