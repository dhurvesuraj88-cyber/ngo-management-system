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
public class UpdateSocialSharingRequest {

    @Size(max = 500)
    private String facebookUrl;

    @Size(max = 500)
    private String instagramUrl;

    @Size(max = 500)
    private String linkedinUrl;

    @Size(max = 500)
    private String twitterUrl;

    @Size(max = 500)
    private String whatsappShareUrl;
}
