package com.ngo.profile.dto.response;

import java.time.LocalDateTime;

import com.ngo.profile.entity.enums.AccountType;
import com.ngo.profile.entity.enums.RecordStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccountResponse {

    private Long id;

    private String bankName;

    private String branchName;

    private String ifsc;

    private String accountNumber;

    private String accountHolder;

    private AccountType accountType;

    private boolean primaryAccount;

    private String cancelledCheque;

    private RecordStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}