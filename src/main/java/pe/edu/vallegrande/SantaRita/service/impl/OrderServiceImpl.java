package pe.edu.vallegrande.SantaRita.service.impl;

import pe.edu.vallegrande.SantaRita.dto.OrderRequest;
import pe.edu.vallegrande.SantaRita.dto.OrderResponse;
import pe.edu.vallegrande.SantaRita.model.Order;
import pe.edu.vallegrande.SantaRita.model.OrderDetails;
import pe.edu.vallegrande.SantaRita.repository.OrderRepository;
import pe.edu.vallegrande.SantaRita.repository.ProductRepository;
import pe.edu.vallegrande.SantaRita.repository.UserRepository;
import pe.edu.vallegrande.SantaRita.service.OrderService;

import net.sf.jasperreports.engine.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final DataSource dataSource;

    public OrderServiceImpl(UserRepository userRepository, ProductRepository productRepository,
                            OrderRepository orderRepository, DataSource dataSource) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.dataSource = dataSource;
    }

    @Override
    public List<OrderResponse> listAll() {
        return orderRepository.findAll()
                .stream()
                .map(OrderServiceImpl::toDto)
                .toList();
    }

    @Override
    public List<OrderResponse> listByState(String state) {
        return orderRepository.findByActive(state)
                .stream()
                .map(OrderServiceImpl::toDto)
                .toList();
    }

    @Override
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

        for (OrderRequest.ProductRequest pr : request.getProducts()) {
            var product = productRepository.findById(pr.getId_product())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            product.setStock(product.getStock().subtract(BigInteger.valueOf(pr.getQuantity())));
            productRepository.save(product);

            BigDecimal subtotal = product.getPrecio().multiply(BigDecimal.valueOf(pr.getQuantity()));

            OrderDetails d = new OrderDetails();
            d.setProduct(product);
            d.setCantidad(pr.getQuantity());
            d.setSubtotal(subtotal);
            d.setOrder(order);
            d.setActive("A");

            details.add(d);
            total = total.add(subtotal);
        }

        order.setTotal(total);
        order.setOrderDetails(details);

        return toDto(orderRepository.save(order));
    }

    @Override
    @Transactional
    public OrderResponse update(Long id_order, OrderRequest request) {
        Order order = orderRepository.findById(id_order)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Revertir stock anterior
        for (OrderDetails oldDetail : order.getOrderDetails()) {
            var oldProduct = oldDetail.getProduct();
            oldProduct.setStock(oldProduct.getStock().add(BigInteger.valueOf(oldDetail.getCantidad())));
            productRepository.save(oldProduct);
        }

        // Limpiar detalles antiguos
        order.getOrderDetails().clear();
        orderRepository.save(order);

        // Actualizar usuario y método de pago
        var user = userRepository.findById(request.getId_user())
                .orElseThrow(() -> new RuntimeException("User not found"));
        order.setUser(user);
        order.setPayment_method(request.getPayment_method());

        // Agregar detalles nuevos
        List<OrderDetails> newDetails = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderRequest.ProductRequest pr : request.getProducts()) {
            var product = productRepository.findById(pr.getId_product())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            product.setStock(product.getStock().subtract(BigInteger.valueOf(pr.getQuantity())));
            productRepository.save(product);

            BigDecimal subtotal = product.getPrecio().multiply(BigDecimal.valueOf(pr.getQuantity()));

            OrderDetails d = new OrderDetails();
            d.setProduct(product);
            d.setCantidad(pr.getQuantity());
            d.setSubtotal(subtotal);
            d.setOrder(order);
            d.setActive("A");

            newDetails.add(d);
            total = total.add(subtotal);
        }

        order.setOrderDetails(newDetails);
        order.setTotal(total);

        return toDto(orderRepository.save(order));
    }

    @Override
    @Transactional
    public OrderResponse changeState(Long id_order) {
        Order order = orderRepository.findById(id_order)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setActive(order.getActive().equals("A") ? "R" : "A");
        return toDto(orderRepository.save(order));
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

        // ✅ Tomar exactamente lo que está en DB, sin sumar cantidades
        List<OrderResponse.ProductDetailDto> productsDto = new ArrayList<>();
        for (OrderDetails d : order.getOrderDetails()) {
            OrderResponse.ProductDetailDto pd = new OrderResponse.ProductDetailDto();
            pd.setId_product(d.getProduct().getId());
            pd.setProduct_name(d.getProduct().getNombre());
            pd.setDescription(d.getProduct().getDescripcion());
            pd.setPrice(d.getProduct().getPrecio());
            pd.setQuantity(d.getCantidad().intValue()); // exacto de DB
            pd.setSubtotal(d.getSubtotal());           // exacto de DB
            productsDto.add(pd);
        }
        dto.setProducts(productsDto);

        return dto;
    }

    @Override
    public byte[] generateJasperPdfReport() throws Exception {
        InputStream stream = new ClassPathResource("reports/order_full.jrxml").getInputStream();
        JasperReport report = JasperCompileManager.compileReport(stream);

        JasperPrint print = JasperFillManager.fillReport(
                report,
                new HashMap<>(),
                dataSource.getConnection()
        );

        return JasperExportManager.exportReportToPdf(print);
    }
}
