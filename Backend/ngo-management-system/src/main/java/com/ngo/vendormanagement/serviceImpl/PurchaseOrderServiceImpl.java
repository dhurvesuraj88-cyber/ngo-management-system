package com.ngo.vendormanagement.serviceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.vendormanagement.dto.request.PurchaseOrderRequest;
import com.ngo.vendormanagement.dto.response.PurchaseOrderResponse;
import com.ngo.vendormanagement.entity.PurchaseOrder;
import com.ngo.vendormanagement.entity.VendorRegistration;
import com.ngo.vendormanagement.repository.PurchaseOrderRepository;
import com.ngo.vendormanagement.repository.VendorRegistrationRepository;
import com.ngo.vendormanagement.service.PurchaseOrderService;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final VendorRegistrationRepository vendorRegistrationRepository;

    public PurchaseOrderServiceImpl(
            PurchaseOrderRepository purchaseOrderRepository,
            VendorRegistrationRepository vendorRegistrationRepository) {

        this.purchaseOrderRepository = purchaseOrderRepository;
        this.vendorRegistrationRepository = vendorRegistrationRepository;
    }

    @Override
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request) {

        VendorRegistration vendor = vendorRegistrationRepository.findById(request.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        PurchaseOrder purchaseOrder = new PurchaseOrder();

        purchaseOrder.setPoNumber(request.getPoNumber());
        purchaseOrder.setVendor(vendor);
        purchaseOrder.setOrderDate(request.getOrderDate());
        purchaseOrder.setExpectedDeliveryDate(request.getExpectedDeliveryDate());
        purchaseOrder.setItemName(request.getItemName());
        purchaseOrder.setQuantity(request.getQuantity());
        purchaseOrder.setUnitPrice(request.getUnitPrice());
        purchaseOrder.setPaymentTerms(request.getPaymentTerms());
        purchaseOrder.setDeliveryAddress(request.getDeliveryAddress());
        purchaseOrder.setOrderStatus(request.getOrderStatus());
        purchaseOrder.setRemarks(request.getRemarks());

        if (request.getQuantity() != null && request.getUnitPrice() != null) {
            purchaseOrder.setTotalAmount(
                    request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        }

        return mapToResponse(purchaseOrderRepository.save(purchaseOrder));
    }

    @Override
    public PurchaseOrderResponse updatePurchaseOrder(Long purchaseOrderId, PurchaseOrderRequest request) {

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new RuntimeException("Purchase Order not found"));

        VendorRegistration vendor = vendorRegistrationRepository.findById(request.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        purchaseOrder.setPoNumber(request.getPoNumber());
        purchaseOrder.setVendor(vendor);
        purchaseOrder.setOrderDate(request.getOrderDate());
        purchaseOrder.setExpectedDeliveryDate(request.getExpectedDeliveryDate());
        purchaseOrder.setItemName(request.getItemName());
        purchaseOrder.setQuantity(request.getQuantity());
        purchaseOrder.setUnitPrice(request.getUnitPrice());
        purchaseOrder.setPaymentTerms(request.getPaymentTerms());
        purchaseOrder.setDeliveryAddress(request.getDeliveryAddress());
        purchaseOrder.setOrderStatus(request.getOrderStatus());
        purchaseOrder.setRemarks(request.getRemarks());

        if (request.getQuantity() != null && request.getUnitPrice() != null) {
            purchaseOrder.setTotalAmount(
                    request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        }

        return mapToResponse(purchaseOrderRepository.save(purchaseOrder));
    }

    @Override
    public PurchaseOrderResponse getPurchaseOrderById(Long purchaseOrderId) {

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new RuntimeException("Purchase Order not found"));

        return mapToResponse(purchaseOrder);
    }

    @Override
    public List<PurchaseOrderResponse> getAllPurchaseOrders() {

        return purchaseOrderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePurchaseOrder(Long purchaseOrderId) {

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new RuntimeException("Purchase Order not found"));

        purchaseOrderRepository.delete(purchaseOrder);
    }

    private PurchaseOrderResponse mapToResponse(PurchaseOrder purchaseOrder) {

        PurchaseOrderResponse response = new PurchaseOrderResponse();

        response.setPurchaseOrderId(purchaseOrder.getPurchaseOrderId());
        response.setPoNumber(purchaseOrder.getPoNumber());

        if (purchaseOrder.getVendor() != null) {
            response.setVendorId(purchaseOrder.getVendor().getVendorId());
            response.setVendorName(purchaseOrder.getVendor().getVendorName());
        }

        response.setOrderDate(purchaseOrder.getOrderDate());
        response.setExpectedDeliveryDate(purchaseOrder.getExpectedDeliveryDate());
        response.setItemName(purchaseOrder.getItemName());
        response.setQuantity(purchaseOrder.getQuantity());
        response.setUnitPrice(purchaseOrder.getUnitPrice());
        response.setTotalAmount(purchaseOrder.getTotalAmount());
        response.setPaymentTerms(purchaseOrder.getPaymentTerms());
        response.setDeliveryAddress(purchaseOrder.getDeliveryAddress());
        response.setOrderStatus(purchaseOrder.getOrderStatus());
        response.setRemarks(purchaseOrder.getRemarks());
        response.setCreatedAt(purchaseOrder.getCreatedAt());
        response.setUpdatedAt(purchaseOrder.getUpdatedAt());

        return response;
    }
}