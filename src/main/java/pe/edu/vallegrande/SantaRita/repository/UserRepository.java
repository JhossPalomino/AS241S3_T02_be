package pe.edu.vallegrande.SantaRita.repository;

import pe.edu.vallegrande.SantaRita.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByActive(String active); // Devuelve sólo los usuarios activos
    List<User> findByTipo(char tipo);
    List<User> findByActiveAndTipo(String active, char tipo);

}
