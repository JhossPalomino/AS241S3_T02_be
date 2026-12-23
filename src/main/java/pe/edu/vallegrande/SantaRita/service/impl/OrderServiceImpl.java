package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;
import pe.edu.vallegrande.SantaRita.model.Order;
import pe.edu.vallegrande.SantaRita.model.OrderDetails;
import pe.edu.vallegrande.SantaRita.repository.OrderRepository;
import pe.edu.vallegrande.SantaRita.repository.ProductRepository;
import pe.edu.vallegrande.SantaRita.repository.UserRepository;
import pe.edu.vallegrande.SantaRita.service.OrderService;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;



@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(UserRepository userRepository, ProductRepository productRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public List<OrderResponse> listAll() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(OrderServiceImpl::toDto).collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse save(OrderRequest request) {
        var user = userRepository.findById(request.getId_user())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Order order = new Order();
        order.setUser(user);
        order.setFecha_orden(java.time.LocalDate.now());
        order.setActive("A");
        order.setPayment_method(request.getPayment_method());
        order.setStatus("C");

        List<OrderDetails> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderRequest.ProductRequest pr: request.getProducts()) {
            var product = productRepository.findById(pr.getId_product())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            product.setStock(product.getStock().subtract(java.math.BigInteger.valueOf(pr.getQuantity())));
            productRepository.save(product);

            BigDecimal subtotal = product.getPrecio().multiply(BigDecimal.valueOf(pr.getQuantity()));
            OrderDetails detail = new OrderDetails();
            detail.setProduct(product);
            detail.setCantidad(pr.getQuantity());
            detail.setSubtotal(subtotal);
            detail.setOrder(order);
            detail.setActive("A");

            details.add(detail);
            total = total.add(subtotal);
        }
        
        order.setTotal(total);
        order.setOrderDetails(details);

        Order saved = orderRepository.save(order);
        return toDto(saved);
    }
   
    public static OrderResponse toDto(Order order) {
        OrderResponse dto = new OrderResponse();
        dto.setId_order(order.getId());
        dto.setOrder_date(order.getFecha_orden());
        dto.setTotal(order.getTotal());
        dto.setState(order.getActive());
        dto.setStatus(order.getStatus());
        dto.setPayment_method(order.getPayment_method());

        OrderResponse.UserDto u = new OrderResponse.UserDto();
        u.setId_user(order.getUser().getId());
        u.setDni(order.getUser().getDni());
        u.setNames(order.getUser().getNombre());
        u.setLast_names(order.getUser().getApellido());
        dto.setUser(u);

        dto.setProducts(
            order.getOrderDetails().stream().map(d -> {
                OrderResponse.ProductDetailDto pd = new OrderResponse.ProductDetailDto();
                pd.setId_product(d.getProduct().getId());
                pd.setProduct_name(d.getProduct().getNombre());
                pd.setDescription(d.getProduct().getDescripcion());
                pd.setPrice(d.getProduct().getPrecio());
                pd.setQuantity(d.getCantidad().intValue());
                pd.setSubtotal(d.getSubtotal());
                return pd;
            }).collect(Collectors.toList())
        );

        return dto;
    }


    /*@Override
    public byte[] generateJasperPdfReport() throws Exception {
        InputStream jrxmlStream = new ClassPathResource("reports/order.jrxml").getInputStream();
        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

         Map<String, Object> params = new HashMap<>();

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
          return JasperExportManager.exportReportToPdf(jasperPrint);
    }*/
}