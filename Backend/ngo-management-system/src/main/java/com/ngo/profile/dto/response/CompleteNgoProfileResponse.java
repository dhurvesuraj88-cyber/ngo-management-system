package com.ngo.profile.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompleteNgoProfileResponse {

    private NgoResponse ngo;

    private RegistrationResponse registration;

    private TaxDetailsResponse taxDetails;

    private TaxExemptionResponse taxExemption;

    private FcraResponse fcra;

    private List<BankAccountResponse> bankAccounts;

    private List<BranchResponse> branches;
}