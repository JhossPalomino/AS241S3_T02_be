package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.model.Product;
import pe.edu.vallegrande.SantaRita.repository.ProductRepository;
import pe.edu.vallegrande.SantaRita.service.ProductService;
import org.springframework.boot.sql.init.dependency.DependsOnDatabaseInitialization;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import org.springframework.data.domain.Sort;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;
import java.util.Map;

@DependsOnDatabaseInitialization
@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final DataSource dataSource;

    public ProductServiceImpl(ProductRepository productRepository, DataSource dataSource) {
        this.productRepository = productRepository;
        this.dataSource = dataSource;
    }

    @Override
    public List<Product> findAll() {
        log.info("Listando Datos: ");
        return productRepository.findAll(Sort.by("id"));
    }

    @Override
    public Optional<Product> findById(Long id) {
        log.info("Listando Datos por ID: ");
        return productRepository.findById(id);
    }

    @Override
    public Product save(Product product) {
        try {
            log.info("Guardando producto: {}", product);
            return productRepository.save(product);
        } catch (Exception e) {
            log.error("Error al guardar producto: ", e);
            throw e;
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            log.info("Eliminando lógicamente el producto con ID: {}", id);
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
            product.setActive("I"); // Marca el producto como inactivo
            productRepository.save(product); // Guarda los cambios
            log.info("Producto marcado como inactivo exitosamente.");
        } catch (Exception e) {
            log.error("Error al eliminar lógicamente el producto con ID: {}", id, e);
            throw new RuntimeException("Error al eliminar lógicamente el producto con ID: " + id, e);
        }
    }

    @Override
    public Product update(Product product) {
        try {
            log.info("Actualizando producto: {}", product);
            return productRepository.save(product); // Spring Data JPA utiliza `save` tanto para insertar como para
                                                    // actualizar.
        } catch (Exception e) {
            log.error("Error al actualizar producto: ", e);
            throw e;
        }
    }

    @Override
    public void restoreById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        product.setActive("A"); // Cambia el estado a activo
        productRepository.save(product);
    }

    @Override
    public List<Product> findByActive(String active) {
        log.info("Listando productos con estado: " + active);
        return productRepository.findByActive(active);
    }

    @Override
    public List<Product> findByIdCategory(Long idCategory) {
        try {
            if (idCategory == 0) {
                log.warn("ID de categoría es null. Listando todos los productos.");
                return productRepository.findAll();
            }

            log.info("Listando productos por categoría ID: " + idCategory);
            return productRepository.findByIdCategory(idCategory);
        } catch (Exception e) {
            log.error("❌ Error al filtrar por categoría. Fallback a todos los productos.", e);
            return productRepository.findAll();
        }
    }

    @Override
    public byte[] generateJasperPdfReport() throws Exception {
        InputStream jrxmlStream = new ClassPathResource("reports/product.jrxml").getInputStream();
        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

        Map<String, Object> params = new HashMap<>();

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

}