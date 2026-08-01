package com.ngo.vendormanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.vendormanagement.dto.request.PurchaseOrderRequest;
import com.ngo.vendormanagement.dto.response.PurchaseOrderResponse;
import com.ngo.vendormanagement.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
@CrossOrigin(origins = "*")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderResponse> createPurchaseOrder(
            @RequestBody PurchaseOrderRequest request) {

        PurchaseOrderResponse response =
                purchaseOrderService.createPurchaseOrder(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderResponse>> getAllPurchaseOrders() {

        List<PurchaseOrderResponse> response =
                purchaseOrderService.getAllPurchaseOrders();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{purchaseOrderId}")
    public ResponseEntity<PurchaseOrderResponse> getPurchaseOrderById(
            @PathVariable Long purchaseOrderId) {

        PurchaseOrderResponse response =
                purchaseOrderService.getPurchaseOrderById(purchaseOrderId);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{purchaseOrderId}")
    public ResponseEntity<PurchaseOrderResponse> updatePurchaseOrder(
            @PathVariable Long purchaseOrderId,
            @RequestBody PurchaseOrderRequest request) {

        PurchaseOrderResponse response =
                purchaseOrderService.updatePurchaseOrder(purchaseOrderId, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{purchaseOrderId}")
    public ResponseEntity<String> deletePurchaseOrder(
            @PathVariable Long purchaseOrderId) {

        purchaseOrderService.deletePurchaseOrder(purchaseOrderId);

        return ResponseEntity.ok("Purchase Order deleted successfully.");
    }
}