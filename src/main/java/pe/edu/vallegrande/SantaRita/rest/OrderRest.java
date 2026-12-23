package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;
import pe.edu.vallegrande.SantaRita.service.OrderService;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/order")
public class OrderRest {

    private final OrderService orderService;
    //private static int correlativo = 0;

    public OrderRest(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @PostMapping("/save")
    public OrderResponse save(@RequestBody OrderRequest orderRequest) {
        return orderService.save(orderRequest);
    }

    @GetMapping("/list")
    public List<OrderResponse> list() {
        return orderService.listAll();
    }
    
    
    /*@GetMapping("/pdf")
    public ResponseEntity<byte[]> generateJasperPdfReport() {
        try {
            byte[] pdf = orderService.generateJasperPdfReport();
            String nombre = "reporte_orden_N_" + "%03d".formatted(correlativo) + ".pdf";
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
    }*/
}
