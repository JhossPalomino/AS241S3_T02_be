package pe.edu.vallegrande.SantaRita.service;

import java.util.List;
import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;

public interface OrderService {

    OrderResponse save(OrderRequest orderRequest);
    List<OrderResponse> listAll();

    // NUEVOS
    List<OrderResponse> listByState(String state);

    OrderResponse update(Long id_order, OrderRequest request);

    OrderResponse changeState(Long id_order);

    byte[] generateJasperPdfReport() throws Exception;
}
