package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.dto.PurchaseRequest;
import pe.edu.vallegrande.SantaRita.dto.PurchaseResponse;
import pe.edu.vallegrande.SantaRita.service.PurchaseService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/purchase")
public class PurchaseRest {

    private final PurchaseService purchaseService;

    public PurchaseRest(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping("/list")
    public List<PurchaseResponse> list() {
        return purchaseService.listAll();
    }

    @PostMapping("/save")
    public PurchaseResponse save(@RequestBody PurchaseRequest purchaseRequest) {
        return purchaseService.save(purchaseRequest);
    }

    @GetMapping("/{id}")
    public PurchaseResponse getById(@PathVariable Long id) {
        return purchaseService.getById(id);
    }

    @PutMapping("/update/{id}")
    public PurchaseResponse update(@PathVariable Long id, @RequestBody PurchaseRequest request) {
        return purchaseService.update(id, request);
    }

    @PatchMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        purchaseService.delete(id);
    }

    @PatchMapping("/restore/{id}")
    public void restore(@PathVariable Long id) {
        purchaseService.restore(id);
    }

    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> generatePdf(@PathVariable Long id) throws Exception {
        byte[] pdfBytes = purchaseService.generatePdf(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "boletaPurchase.pdf");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

}
