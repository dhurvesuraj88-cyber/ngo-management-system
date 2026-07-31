package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.request.CreateOnlinePaymentRequest;
import com.ngo.donation.dto.response.OnlinePaymentResponse;
import com.ngo.donation.entity.DonationOnlinePayment;
import com.ngo.donation.entity.enums.DonationMode;

@Component
public class OnlinePaymentMapper {

    public DonationOnlinePayment toEntity(CreateOnlinePaymentRequest request, DonationMode gateway) {

        if (request == null) {
            return null;
        }

        return DonationOnlinePayment.builder()
                .gateway(gateway)
                .gatewayOrderId(request.getGatewayOrderId())
                .transactionId(request.getTransactionId())
                .gatewayReference(request.getGatewayReference())
                .paymentDate(request.getPaymentDate())
                .failureReason(request.getFailureReason())
                .build();
    }

    public void updateEntity(CreateOnlinePaymentRequest request, DonationOnlinePayment entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setGatewayOrderId(request.getGatewayOrderId());
        entity.setTransactionId(request.getTransactionId());
        entity.setGatewayReference(request.getGatewayReference());
        entity.setPaymentDate(request.getPaymentDate());
        entity.setFailureReason(request.getFailureReason());
    }

    public OnlinePaymentResponse toResponse(DonationOnlinePayment entity) {

        if (entity == null) {
            return null;
        }

        return OnlinePaymentResponse.builder()
                .id(entity.getId())
                .gateway(entity.getGateway())
                .gatewayOrderId(entity.getGatewayOrderId())
                .transactionId(entity.getTransactionId())
                .gatewayReference(entity.getGatewayReference())
                .paymentStatus(entity.getPaymentStatus())
                .paymentDate(entity.getPaymentDate())
                .failureReason(entity.getFailureReason())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
