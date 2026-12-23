package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    
    // Método existente para filtrar solo por estado (Active)
    List<User> findByActive(String active); 

    /**
     * Busca usuarios que coinciden con el estado de actividad (Active) y el Tipo de Documento (TipoDocumento).
     * Esto se basa en el campo 'tipoDocumento' de la entidad User.
     */
    List<User> findByActiveAndTipoDocumento(String active, String tipoDocumento); 

    /**
     * Busca usuarios solamente por su Tipo de Documento (TipoDocumento).
     */
    List<User> findByTipoDocumento(String tipoDocumento);
}