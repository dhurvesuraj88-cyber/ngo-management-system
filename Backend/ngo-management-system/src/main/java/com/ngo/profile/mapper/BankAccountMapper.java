package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateBankAccountRequest;
import com.ngo.profile.dto.request.UpdateBankAccountRequest;
import com.ngo.profile.dto.response.BankAccountResponse;
import com.ngo.profile.entity.NgoBankAccount;

@Component
public class BankAccountMapper {

    public NgoBankAccount toEntity(CreateBankAccountRequest request) {

        if (request == null) {
            return null;
        }

        return NgoBankAccount.builder()
                .bankName(request.getBankName())
                .branchName(request.getBranchName())
                .ifsc(request.getIfsc())
                .accountNumber(request.getAccountNumber())
                .accountHolder(request.getAccountHolder())
                .accountType(request.getAccountType())
                .primaryAccount(request.isPrimaryAccount())
                .cancelledCheque(request.getCancelledCheque())
                .status(request.getStatus())
                .build();
    }

    public void updateEntity(UpdateBankAccountRequest request, NgoBankAccount entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setBankName(request.getBankName());
        entity.setBranchName(request.getBranchName());
        entity.setIfsc(request.getIfsc());
        entity.setAccountNumber(request.getAccountNumber());
        entity.setAccountHolder(request.getAccountHolder());
        entity.setAccountType(request.getAccountType());
        entity.setPrimaryAccount(request.isPrimaryAccount());
        entity.setCancelledCheque(request.getCancelledCheque());
        entity.setStatus(request.getStatus());
    }

    public BankAccountResponse toResponse(NgoBankAccount entity) {

        if (entity == null) {
            return null;
        }

        return BankAccountResponse.builder()
                .id(entity.getId())
                .bankName(entity.getBankName())
                .branchName(entity.getBranchName())
                .ifsc(entity.getIfsc())
                .accountNumber(entity.getAccountNumber())
                .accountHolder(entity.getAccountHolder())
                .accountType(entity.getAccountType())
                .primaryAccount(entity.isPrimaryAccount())
                .cancelledCheque(entity.getCancelledCheque())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}