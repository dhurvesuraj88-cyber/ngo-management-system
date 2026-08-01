package com.ngo.vendormanagement.service;

import java.util.List;

import com.ngo.vendormanagement.dto.request.PurchaseOrderRequest;
import com.ngo.vendormanagement.dto.response.PurchaseOrderResponse;

public interface PurchaseOrderService {

    PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request);

    PurchaseOrderResponse updatePurchaseOrder(Long purchaseOrderId,
                                              PurchaseOrderRequest request);

    PurchaseOrderResponse getPurchaseOrderById(Long purchaseOrderId);

    List<PurchaseOrderResponse> getAllPurchaseOrders();

    void deletePurchaseOrder(Long purchaseOrderId);

}