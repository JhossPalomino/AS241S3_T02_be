package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.model.User;
import pe.edu.vallegrande.SantaRita.repository.UserRepository;
import pe.edu.vallegrande.SantaRita.service.UserService;
import org.springframework.boot.sql.init.dependency.DependsOnDatabaseInitialization;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Sort;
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
import javax.sql.DataSource; 
import org.springframework.util.StringUtils; 

@DependsOnDatabaseInitialization
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final DataSource dataSource; 

    public UserServiceImpl(UserRepository userRepository, DataSource dataSource) {
        this.userRepository = userRepository;
        this.dataSource = dataSource;
    }

    // ... (Métodos de negocio existentes: findAll, findById, save, update, deleteById, restoreById, findByActive)

    @Override
    public List<User> findAll() {
        log.info("Listando todos los usuarios."); 
        return userRepository.findAll(Sort.by("id"));
    }

    @Override
    public Optional<User> findById(Long id) {
        log.info("Buscando usuario por ID: {}", id);
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        try {
            log.info("Guardando nuevo usuario: {}", user.getNombre());
            return userRepository.save(user);
        } catch (Exception e) {
            log.error("Error al guardar usuario: {}", user.getNombre(), e);
            throw new RuntimeException("Error al guardar el usuario.", e);
        }
    }

    @Override
    public User update(User user) {
        try {
            log.info("Actualizando usuario con ID: {}", user.getId());
            return userRepository.save(user);
        } catch (Exception e) {
            log.error("Error al actualizar usuario con ID: {}", user.getId(), e);
            throw new RuntimeException("Error al actualizar el usuario.", e);
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            log.info("Eliminando lógicamente el usuario con ID: {}", id);
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
            user.setActive("I");
            userRepository.save(user);
            log.info("Usuario con ID {} marcado como inactivo exitosamente.", id);
        } catch (Exception e) {
            log.error("Error al eliminar lógicamente el usuario con ID: {}", id, e);
            throw new RuntimeException("Error al eliminar lógicamente el usuario con ID: " + id, e);
        }
    }

    @Override
    public void restoreById(Long id) {
        try { 
            log.info("Intentando restaurar lógicamente el usuario con ID: {}", id);
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado para restaurar con ID: " + id));

            user.setActive("A");
            userRepository.save(user);
            log.info("Usuario con ID {} restaurado exitosamente.", id);
        } catch (Exception e) {
            log.error("Error al restaurar lógicamente el usuario con ID: {}", id, e);
            throw new RuntimeException("Error al restaurar lógicamente el usuario con ID: " + id, e);
        } 
    }

    @Override
    public List<User> findByActive(String active) {
        log.info("Listando usuarios por estado activo: {}.", active); 
        return userRepository.findByActive(active); 
    }
    
    // Implementación del método de filtrado combinado
    @Override
    public List<User> findByActiveAndTipoDocumento(String state, String tipoDocumento) {
        boolean filterByState = StringUtils.hasText(state);
        boolean filterByTipoDocumento = StringUtils.hasText(tipoDocumento);
        
        log.info("Filtros aplicados: Estado={} ({}), TipoDocumento={} ({})", state, filterByState, tipoDocumento, filterByTipoDocumento);

        if (filterByState && filterByTipoDocumento) {
            // Caso 1: Filtrar por ESTADO y TIPO DE DOCUMENTO
            log.info("Buscando por Estado {} Y TipoDocumento {}", state, tipoDocumento);
            return userRepository.findByActiveAndTipoDocumento(state, tipoDocumento); 
        } else if (filterByState) {
            // Caso 2: Filtrar solo por ESTADO
            log.info("Buscando solo por Estado: {}", state);
            return userRepository.findByActive(state);
        } else if (filterByTipoDocumento) {
            // Caso 3: Filtrar solo por TIPO DE DOCUMENTO
            log.info("Buscando solo por TipoDocumento: {}", tipoDocumento);
            return userRepository.findByTipoDocumento(tipoDocumento); 
        } else {
            // Caso 4: Sin filtros
            log.warn("Ambos filtros son nulos o vacíos. Devolviendo todos los usuarios.");
            return userRepository.findAll();
        }
    }


   @Override
    public byte[] generateJasperPdfReport() throws Exception {
        InputStream jrxmlStream = new ClassPathResource("reports/user.jrxml").getInputStream();
        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);
        
        Map<String, Object> params = new HashMap<>();

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}