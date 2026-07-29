package com.ngo.fundraising.service.impl;

import com.ngo.fundraising.dto.request.CreateQrPaymentRequest;
import com.ngo.fundraising.dto.request.UpdateQrPaymentRequest;
import com.ngo.fundraising.dto.response.QrPaymentResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.QrPayment;
import com.ngo.fundraising.exception.DuplicateResourceException;
import com.ngo.fundraising.exception.ResourceNotFoundException;
import com.ngo.fundraising.mapper.QrPaymentMapper;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.fundraising.repository.QrPaymentRepository;
import com.ngo.fundraising.service.QrPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class QrPaymentServiceImpl implements QrPaymentService {

    private final CampaignRepository campaignRepository;
    private final QrPaymentRepository qrPaymentRepository;
    private final QrPaymentMapper qrPaymentMapper;

    // ============================================================
    // PRIVATE HELPERS
    // ============================================================

    private Campaign getCampaignEntity(Long campaignId) {

        return campaignRepository.findByIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Campaign", campaignId));
    }

    private QrPayment getQrPaymentEntity(Long campaignId) {

        return qrPaymentRepository.findByCampaignIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("QrPayment", campaignId));
    }

    // ============================================================
    // QR PAYMENT MANAGEMENT
    // ============================================================

    @Override
    public QrPaymentResponse generateQrPayment(Long campaignId, CreateQrPaymentRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        if (qrPaymentRepository.existsByCampaignIdAndDeletedFalse(campaignId)) {
            throw DuplicateResourceException.forField("QrPayment", "campaignId", campaignId);
        }

        QrPayment qrPayment = qrPaymentMapper.toEntity(request);
        qrPayment.setCampaign(campaign);

        qrPayment = qrPaymentRepository.save(qrPayment);

        return qrPaymentMapper.toResponse(qrPayment);
    }

    @Override
    public QrPaymentResponse updateQrPayment(Long campaignId, UpdateQrPaymentRequest request) {

        getCampaignEntity(campaignId);

        QrPayment qrPayment = getQrPaymentEntity(campaignId);

        qrPaymentMapper.updateEntity(request, qrPayment);

        qrPayment = qrPaymentRepository.save(qrPayment);

        return qrPaymentMapper.toResponse(qrPayment);
    }

    @Override
    public QrPaymentResponse disableQrPayment(Long campaignId) {

        getCampaignEntity(campaignId);

        QrPayment qrPayment = getQrPaymentEntity(campaignId);

        qrPayment.setQrActive(false);

        qrPayment = qrPaymentRepository.save(qrPayment);

        return qrPaymentMapper.toResponse(qrPayment);
    }

    @Override
    @Transactional(readOnly = true)
    public QrPaymentResponse getQrPayment(Long campaignId) {

        getCampaignEntity(campaignId);

        return qrPaymentMapper.toResponse(getQrPaymentEntity(campaignId));
    }
}
