package pe.edu.vallegrande.SantaRita.service;

import java.util.List;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;

public interface OrderService {

    OrderResponse save(OrderRequest orderRequest);
    List<OrderResponse> listAll();

    //byte[] generateJasperPdfReport() throws Exception;
}