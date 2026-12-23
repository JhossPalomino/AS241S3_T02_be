package pe.edu.vallegrande.SantaRita.rest;

import java.util.List;
import java.util.Optional;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import pe.edu.vallegrande.SantaRita.model.Supplier;
import pe.edu.vallegrande.SantaRita.service.SupplierService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/supplier")
public class SupplierRest {

    private final SupplierService supplierService;
    private static int correlativo = 0;

    public SupplierRest(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<Supplier> findAll() {
        return supplierService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Supplier> findById(@PathVariable Long id) {
        return supplierService.findById(id);
    }

    @PostMapping("/save")
    public Supplier save(@RequestBody Supplier supplier) {
        return supplierService.save(supplier);
    }

    @PutMapping("/update")
    public Supplier update(@RequestBody Supplier supplier) {
        return supplierService.update(supplier);
    }

    @PatchMapping("/delete/{id}")
    public ResponseEntity<String> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteById(id);
        return ResponseEntity.ok("Proveedor eliminado exitosamente.");
    }

    @PatchMapping("/restore/{id}")
    public ResponseEntity<String> restore(@PathVariable Long id) {
        supplierService.restoreById(id);
        return ResponseEntity.ok("Proveedor restaurado exitosamente.");
    }

    @GetMapping("/status/{active}")
    public List<Supplier> getSuppliersByStatus(@PathVariable String active) {
        return supplierService.findByActive(active.toUpperCase());
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generateJasperPdfReport() {
        try {
            byte[] pdf = supplierService.generateJasperPdfReport();
            String nombre = "reporte_proveedor_N_" + "%03d".formatted(correlativo) + ".pdf";
            correlativo++;
            
            return ResponseEntity.ok()
                    //Renombrar el archivo PDF al descargar
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
