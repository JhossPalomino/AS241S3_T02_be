package pe.edu.vallegrande.SantaRita.service;

import java.util.List;

import pe.edu.vallegrande.SantaRita.dto.PurchaseRequest;
import pe.edu.vallegrande.SantaRita.dto.PurchaseResponse;

public interface PurchaseService {

    PurchaseResponse save(PurchaseRequest purchaseRequest);
    List<PurchaseResponse> listAll();

}
