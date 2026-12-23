package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.model.Category;
import pe.edu.vallegrande.SantaRita.repository.CategoryRepository;
import pe.edu.vallegrande.SantaRita.service.CategoryService;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CategoryServiceImpl implements CategoryService{
    
     private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> findAll() {
        log.info("Listando Datos: ");
        return categoryRepository.findAll();
    }

    @Override
    public Optional<Category> findById(Long id) {
        log.info("Listando Datos por ID: ");
        return categoryRepository.findById(id);
    }

    @Override
    public Category save(Category category) {
        try {
            log.info("Guardando categoria: {}", category);
            return categoryRepository.save(category);
        } catch (Exception e) {
            log.error("Error al guardar categoria: ", e);
            throw e;
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            log.info("Eliminando lógicamente la categoria con ID: {}", id);
            Category category = categoryRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Categoria no encontrada con ID: " + id));
            category.setActive("I"); 
            categoryRepository.save(category); 
            log.info("Categoria marcada como inactiva exitosamente.");
        } catch (Exception e) {
            log.error("Error al eliminar lógicamente la categoria con ID: {}", id, e);
            throw new RuntimeException("Error al eliminar lógicamente la categoria con ID: " + id, e);
        }
    }

    @Override
    public Category update(Category category) {
        try {
            log.info("Actualizando la categoria: {}", category);
            return categoryRepository.save(category); 
        } catch (Exception e) {
            log.error("Error al actualizar categoria: ", e);
            throw e;
        }
    }

    @Override
    public void restoreById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        category.setActive("A"); // Cambia el estado a activo
        categoryRepository.save(category);
    }

    @Override
    public List<Category> findByActive(String active) {
        log.info("Listando categorias activas.");
        return categoryRepository.findByActive("A");
    }
    
}
