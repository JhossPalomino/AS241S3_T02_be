package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.dto.OrderResponse;
import pe.edu.vallegrande.SantaRita.dto.PurchaseRequest;
import pe.edu.vallegrande.SantaRita.dto.PurchaseResponse;
import pe.edu.vallegrande.SantaRita.service.PurchaseService;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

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
    
    
}
