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

    byte[] generateJasperPdfReport() throws Exception;

    List<User> findByTipo(char tipo);
    List<User> findByStateAndTipo(String state, char tipo);

}
