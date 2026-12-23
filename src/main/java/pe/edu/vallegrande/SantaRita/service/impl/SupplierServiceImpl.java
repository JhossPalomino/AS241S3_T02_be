package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.model.Supplier;
import pe.edu.vallegrande.SantaRita.repository.SupplierRepository;
import pe.edu.vallegrande.SantaRita.service.SupplierService;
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
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final DataSource dataSource;

    public SupplierServiceImpl(SupplierRepository supplierRepository, DataSource dataSource) {
        this.supplierRepository = supplierRepository;
        this.dataSource = dataSource;
    }

    @Override
    public List<Supplier> findAll() {
        log.info("Listando Datos: ");
        return supplierRepository.findAll(Sort.by("id"));
    }

    @Override
    public Optional<Supplier> findById(Long id) {
        log.info("Listando Datos por ID: ");
        return supplierRepository.findById(id);
    }

    @Override
    public Supplier save(Supplier supplier) {
        try {
            log.info("Guardando proveedor: {}", supplier);
            return supplierRepository.save(supplier);
        } catch (Exception e) {
            log.error("Error al guardar proveedor: ", e);
            throw e;
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            log.info("Eliminando lógicamente el producto con ID: {}", id);
            Supplier supplier = supplierRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
            supplier.setActive("I"); // Marca el producto como inactivo
            supplierRepository.save(supplier); // Guarda los cambios
            log.info("Producto marcado como inactivo exitosamente.");
        } catch (Exception e) {
            log.error("Error al eliminar lógicamente el producto con ID: {}", id, e);
            throw new RuntimeException("Error al eliminar lógicamente el producto con ID: " + id, e);
        }
    }

    @Override
    public Supplier update(Supplier supplier) {
        try {
            log.info("Actualizando producto: {}", supplier);
            return supplierRepository.save(supplier); // Spring Data JPA utiliza `save` tanto para insertar como para
                                                    // actualizar.
        } catch (Exception e) {
            log.error("Error al actualizar producto: ", e);
            throw e;
        }
    }

    @Override
    public void restoreById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        supplier.setActive("A"); // Cambia el estado a activo
        supplierRepository.save(supplier);
    }

    @Override
    public List<Supplier> findByActive(String active) {
        log.info("Listando productos con estado: " + active);
        return supplierRepository.findByActive(active);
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