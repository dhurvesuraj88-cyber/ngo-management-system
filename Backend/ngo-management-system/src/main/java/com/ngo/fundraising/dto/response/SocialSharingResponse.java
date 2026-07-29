package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialSharingResponse {

    private Long id;

    private Long campaignId;

    private String facebookUrl;

    private String instagramUrl;

    private String linkedinUrl;

    private String twitterUrl;

    private String whatsappShareUrl;

    private long shareCount;

    private LocalDateTime lastSharedDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
