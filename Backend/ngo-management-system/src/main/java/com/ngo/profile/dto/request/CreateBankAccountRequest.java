package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.AccountType;
import com.ngo.profile.entity.enums.RecordStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateBankAccountRequest {

    @NotBlank(message = "Bank name is required")
    private String bankName;

    @NotBlank(message = "Branch name is required")
    private String branchName;

    @NotBlank(message = "IFSC code is required")
    private String ifsc;

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotBlank(message = "Account holder name is required")
    private String accountHolder;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    private boolean primaryAccount;

    private String cancelledCheque;

    private RecordStatus status;
}