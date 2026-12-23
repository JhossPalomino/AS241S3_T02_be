package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.model.User;
import pe.edu.vallegrande.SantaRita.repository.UserRepository;
import pe.edu.vallegrande.SantaRita.service.UserService;
import org.springframework.boot.sql.init.dependency.DependsOnDatabaseInitialization;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.sql.DataSource; // Mantener para compatibilidad con versiones antiguas, o usar jakarta.sql.DataSource si usas Spring Boot 3.x y Jakarta EE 9+

@DependsOnDatabaseInitialization
@Slf4j // Anotación de Lombok para logging
@Service // Marca esta clase como un componente de servicio de Spring
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final DataSource dataSource; // Declaración de DataSource

    // Inyección de dependencias en el constructor
    public UserServiceImpl(UserRepository userRepository, DataSource dataSource) {
        this.userRepository = userRepository;
        this.dataSource = dataSource;
    }

    @Override
    public List<User> findAll() {
        log.info("Listando todos los usuarios."); // Mensaje de log más claro
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Long id) {
        log.info("Buscando usuario por ID: {}", id); // Mensaje de log con el ID
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        try {
            log.info("Guardando nuevo usuario: {}", user.getNombre()); // Log del nombre del usuario
            return userRepository.save(user);
        } catch (Exception e) {
            log.error("Error al guardar usuario: {}", user.getNombre(), e); // Log más detallado del error
            throw new RuntimeException("Error al guardar el usuario.", e); // Lanza una excepción más descriptiva
        }
    }

    @Override
    public User update(User user) {
        try {
            log.info("Actualizando usuario con ID: {}", user.getId()); // Log del ID del usuario
            return userRepository.save(user); // Spring Data JPA utiliza `save` tanto para insertar como para actualizar.
        } catch (Exception e) {
            log.error("Error al actualizar usuario con ID: {}", user.getId(), e); // Log más detallado
            throw new RuntimeException("Error al actualizar el usuario.", e); // Lanza una excepción más descriptiva
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            log.info("Eliminando lógicamente el usuario con ID: {}", id);
            // Busca el usuario por ID, si no existe lanza una RuntimeException
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
            user.setActive("I"); // Marca el usuario como inactivo
            userRepository.save(user); // Guarda los cambios en la base de datos
            log.info("Usuario con ID {} marcado como inactivo exitosamente.", id);
        } catch (Exception e) {
            // Captura y loguea cualquier error durante el proceso de eliminación lógica
            log.error("Error al eliminar lógicamente el usuario con ID: {}", id, e);
            // Relanza una excepción RuntimeException personalizada para que el controlador la maneje.
            throw new RuntimeException("Error al eliminar lógicamente el usuario con ID: " + id, e);
        }
    }

    @Override
    public void restoreById(Long id) {
        try { // INICIO DEL BLOQUE TRY-CATCH AÑADIDO
            log.info("Intentando restaurar lógicamente el usuario con ID: {}", id);
            // Busca el usuario por ID. Si no se encuentra, lanza una excepción.
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado para restaurar con ID: " + id));

            // Si el usuario ya está activo y se intenta restaurar, puedes añadir una lógica aquí.
            // Por ejemplo:
            // if (user.getActive().equals("A")) {
            //     log.warn("El usuario con ID {} ya está activo. No se requiere restauración.", id);
            //     // Puedes optar por no lanzar una excepción y simplemente retornar.
            //     return;
            // }

            user.setActive("A"); // Cambia el estado a activo
            userRepository.save(user); // Guarda los cambios en la base de datos
            log.info("Usuario con ID {} restaurado exitosamente.", id);
        } catch (Exception e) {
            // Captura cualquier excepción que ocurra durante el proceso de restauración.
            log.error("Error al restaurar lógicamente el usuario con ID: {}", id, e);
            // Relanza una excepción RuntimeException personalizada para que el controlador pueda gestionarla
            // y enviar una respuesta HTTP 500 al frontend, indicando que hubo un problema.
            throw new RuntimeException("Error al restaurar lógicamente el usuario con ID: " + id, e);
        } // FIN DEL BLOQUE TRY-CATCH AÑADIDO
    }

    @Override
    public List<User> findByActive(String active) {
        log.info("Listando usuarios por estado activo: {}.", active); // Log el estado
        return userRepository.findByActive(active); // Usar la variable 'active' pasada como parámetro
    }

    @Override
    public byte[] generateJasperPdfReport() throws Exception {
        InputStream jrxmlStream = new ClassPathResource("reports/user.jrxml").getInputStream();

        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

         Map<String, Object> params = new HashMap<>();

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
          return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    @Override
public List<User> findByTipo(char tipo) {
    return userRepository.findByTipo(tipo);
}

@Override
public List<User> findByStateAndTipo(String state, char tipo) {
    return userRepository.findByActiveAndTipo(state, tipo);
}

    
}
