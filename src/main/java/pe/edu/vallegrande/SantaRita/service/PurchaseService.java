package pe.edu.vallegrande.SantaRita.service;

import java.util.List;

import pe.edu.vallegrande.SantaRita.dto.PurchaseRequest;
import pe.edu.vallegrande.SantaRita.dto.PurchaseResponse;

public interface PurchaseService {

    PurchaseResponse save(PurchaseRequest purchaseRequest);

    PurchaseResponse getById(Long id);

    PurchaseResponse update(Long id, PurchaseRequest request);

    List<PurchaseResponse> listAll();

    void delete(Long id);

    void restore(Long id);

    byte[] generatePdf(Long id) throws Exception;

}
