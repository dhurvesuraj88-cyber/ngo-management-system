package com.ngo.fundraising.service;

import com.ngo.fundraising.dto.request.CreateQrPaymentRequest;
import com.ngo.fundraising.dto.request.UpdateQrPaymentRequest;
import com.ngo.fundraising.dto.response.QrPaymentResponse;

public interface QrPaymentService {

    QrPaymentResponse generateQrPayment(Long campaignId, CreateQrPaymentRequest request);

    QrPaymentResponse updateQrPayment(Long campaignId, UpdateQrPaymentRequest request);

    QrPaymentResponse disableQrPayment(Long campaignId);

    QrPaymentResponse getQrPayment(Long campaignId);
}
