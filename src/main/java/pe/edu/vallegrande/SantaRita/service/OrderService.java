package pe.edu.vallegrande.SantaRita.service;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;

public interface OrderService {

    OrderResponse save(OrderRequest orderRequest);

    //byte[] generateJasperPdfReport() throws Exception;
}