package pe.edu.vallegrande.SantaRita.service;

import pe.edu.vallegrande.SantaRita.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> findAll();

    Optional<User> findById(Long id);

    User save(User user);

    User update(User user);

    public void deleteById(Long id);

    public void restoreById(Long id);

    List<User> findByActive(String active);

    // Método añadido para el filtro combinado
    List<User> findByActiveAndTipoDocumento(String state, String tipoDocumento);

    byte[] generateJasperPdfReport() throws Exception;

}