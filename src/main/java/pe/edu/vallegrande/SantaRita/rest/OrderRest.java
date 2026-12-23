package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;
import pe.edu.vallegrande.SantaRita.service.OrderService;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/order")
public class OrderRest {

    private static int correlativo = 0;
    private final OrderService orderService;

    public OrderRest(OrderService orderService) {
        this.orderService = orderService;
    }

    // CREATE
    @PostMapping("/save")
    public OrderResponse save(@RequestBody OrderRequest orderRequest) {
        return orderService.save(orderRequest);
    }

    // LIST ALL
    @GetMapping("/list")
    public List<OrderResponse> list() {
        return orderService.listAll();
    }

    // LIST BY STATE
    @GetMapping("/list/{state}")
    public List<OrderResponse> listByState(@PathVariable String state) {
        return orderService.listByState(state);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public OrderResponse update(@PathVariable Long id, @RequestBody OrderRequest orderRequest) {
        return orderService.update(id, orderRequest);
    }

    // CHANGE STATE
    @PutMapping("/state/{id}")
    public OrderResponse changeState(@PathVariable Long id) {
        return orderService.changeState(id);
    }

    // PDF
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generateJasperPdfReport() {
        try {
            byte[] pdf = orderService.generateJasperPdfReport();
            String nombre = "reporte_orden_N_" + "%03d".formatted(correlativo) + ".pdf";
            correlativo++;
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
