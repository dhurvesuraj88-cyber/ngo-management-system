package com.ngo.fundraising.mapper;

import com.ngo.fundraising.dto.request.CreateQrPaymentRequest;
import com.ngo.fundraising.dto.request.UpdateQrPaymentRequest;
import com.ngo.fundraising.dto.response.QrPaymentResponse;
import com.ngo.fundraising.entity.QrPayment;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class QrPaymentMapper {

    public QrPayment toEntity(CreateQrPaymentRequest request) {

        if (request == null) {
            return null;
        }

        return QrPayment.builder()
                .qrCodeUrl(request.getQrCodeUrl())
                .paymentProvider(request.getPaymentProvider())
                .upiId(request.getUpiId())
                .bankName(request.getBankName())
                .accountName(request.getAccountName())
                .qrActive(true)
                .generatedDate(LocalDate.now())
                .build();
    }

    public void updateEntity(UpdateQrPaymentRequest request, QrPayment entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getQrCodeUrl() != null) {
            entity.setQrCodeUrl(request.getQrCodeUrl());
        }
        if (request.getPaymentProvider() != null) {
            entity.setPaymentProvider(request.getPaymentProvider());
        }
        if (request.getUpiId() != null) {
            entity.setUpiId(request.getUpiId());
        }
        if (request.getBankName() != null) {
            entity.setBankName(request.getBankName());
        }
        if (request.getAccountName() != null) {
            entity.setAccountName(request.getAccountName());
        }
        if (request.getQrActive() != null) {
            entity.setQrActive(request.getQrActive());
        }
    }

    public QrPaymentResponse toResponse(QrPayment entity) {

        if (entity == null) {
            return null;
        }

        return QrPaymentResponse.builder()
                .id(entity.getId())
                .campaignId(entity.getCampaign() != null ? entity.getCampaign().getId() : null)
                .qrCodeUrl(entity.getQrCodeUrl())
                .paymentProvider(entity.getPaymentProvider())
                .upiId(entity.getUpiId())
                .bankName(entity.getBankName())
                .accountName(entity.getAccountName())
                .qrActive(entity.isQrActive())
                .generatedDate(entity.getGeneratedDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
