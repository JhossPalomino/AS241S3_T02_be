package pe.edu.vallegrande.SantaRita.service;

import java.util.List;
import java.util.Optional;
import pe.edu.vallegrande.SantaRita.model.Category;

public interface CategoryService {
 
    List<Category> findAll();

    Optional<Category> findById(Long id);

    Category save(Category category);

    Category update(Category category);

    public void deleteById(Long id);

    public void restoreById(Long id);

    List<Category> findByActive(String active);

}
