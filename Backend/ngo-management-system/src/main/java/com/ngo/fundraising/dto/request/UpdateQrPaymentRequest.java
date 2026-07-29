package com.ngo.fundraising.dto.request;

import jakarta.validation.constraints.Size;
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
public class UpdateQrPaymentRequest {

    @Size(max = 500)
    private String qrCodeUrl;

    @Size(max = 100)
    private String paymentProvider;

    @Size(max = 100)
    private String upiId;

    @Size(max = 150)
    private String bankName;

    @Size(max = 150)
    private String accountName;

    private Boolean qrActive;
}
