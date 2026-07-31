package com.ngo.donation.dto.request;

import jakarta.validation.constraints.NotBlank;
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
public class VerifyStripePaymentRequest {

    @NotBlank(message = "Stripe payment intent id is required")
    private String paymentIntentId;
}
