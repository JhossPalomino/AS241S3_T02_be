package pe.edu.vallegrande.SantaRita.service;

import pe.edu.vallegrande.SantaRita.model.Supplier;
import java.util.List;
import java.util.Optional;

public interface SupplierService {

    List<Supplier> findAll();

    Optional<Supplier> findById(Long id);

    Supplier save(Supplier supplier);

    Supplier update(Supplier supplier);

    public void deleteById(Long id);

    public void restoreById(Long id);

    List<Supplier> findByActive(String active);

    byte[] generateJasperPdfReport() throws Exception;
}