package pe.edu.vallegrande.SantaRita.service.impl;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import pe.edu.vallegrande.SantaRita.dto.PurchaseRequest;
import pe.edu.vallegrande.SantaRita.dto.PurchaseResponse;
import pe.edu.vallegrande.SantaRita.model.Purchase;
import pe.edu.vallegrande.SantaRita.model.PurchaseDetails;
import pe.edu.vallegrande.SantaRita.repository.PurchaseRepository;
import pe.edu.vallegrande.SantaRita.repository.SupplierRepository;
import pe.edu.vallegrande.SantaRita.repository.ProductRepository;

import pe.edu.vallegrande.SantaRita.service.PurchaseService;

@Slf4j
@Service
public class PurchaseServiceImpl implements PurchaseService {
    
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;
    private final PurchaseRepository purchaseRepository;

    public PurchaseServiceImpl(SupplierRepository supplierRepository, ProductRepository productRepository, PurchaseRepository purchaseRepository) {
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
        this.purchaseRepository = purchaseRepository;
    }
    
    public List<PurchaseResponse> listAll() {
        List<Purchase> purchases = purchaseRepository.findAll();
        return purchases.stream().map(PurchaseServiceImpl::toDto).collect(Collectors.toList());
    }

    @Transactional
    public PurchaseResponse save(PurchaseRequest request) {
        var supplier = supplierRepository.findById(request.getId_supplier())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        Purchase purchase = new Purchase();
        purchase.setSupplier(supplier);
        purchase.setFecha_compra(LocalDate.now());
        purchase.setTipo_documento(request.getDocument_type());
        purchase.setNumero_documento(request.getDocument_number());
        purchase.setActive("A");


        List<PurchaseDetails> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (PurchaseRequest.ProductRequest pr : request.getProducts()) {
        var product = productRepository.findById(pr.getId_product())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // SUMAR stock
        product.setStock(product.getStock().add(BigInteger.valueOf(pr.getQuantity())));
        productRepository.save(product);

        BigDecimal subtotal = pr.getUnit_price().multiply(BigDecimal.valueOf(pr.getQuantity()));
        PurchaseDetails detail = new PurchaseDetails();
        detail.setProduct(product);
        detail.setCantidad(pr.getQuantity());
        detail.setPrecio_unitario(pr.getUnit_price());
        detail.setSubtotal(subtotal);
        detail.setPurchase(purchase);

        details.add(detail);
        total = total.add(subtotal);
    }

    purchase.setTotal(total);
    purchase.setPurchaseDetails(details);

    Purchase saved = purchaseRepository.save(purchase);
    return toDto(saved);
}
   
    public static PurchaseResponse toDto(Purchase purchase) {
    PurchaseResponse dto = new PurchaseResponse();
    dto.setId_purchase(purchase.getId());
    dto.setPurchase_date(purchase.getFecha_compra());
    dto.setTotal(purchase.getTotal());
    dto.setDocument_type(purchase.getTipo_documento());
    dto.setDocument_number(purchase.getNumero_documento());
    dto.setActive(purchase.getActive());

    PurchaseResponse.SupplierDto su = new PurchaseResponse.SupplierDto();
    su.setId_supplier(purchase.getSupplier().getId());
    su.setName(purchase.getSupplier().getName());
    su.setContact_email(purchase.getSupplier().getContact_email());
    su.setRuc(purchase.getSupplier().getRuc());
    dto.setSupplier(su);

    dto.setProducts(
        purchase.getPurchaseDetails().stream().map(d -> {
            PurchaseResponse.ProductDetailDto pd = new PurchaseResponse.ProductDetailDto();
            pd.setId_product(d.getProduct().getId());
            pd.setProduct_name(d.getProduct().getNombre());
            pd.setDescription(d.getProduct().getDescripcion());
            pd.setPrice(d.getPrecio_unitario());
            pd.setQuantity(d.getCantidad().intValue());
            pd.setSubtotal(d.getSubtotal());
            return pd;
        }).collect(Collectors.toList())
    );

    return dto;
}
}
