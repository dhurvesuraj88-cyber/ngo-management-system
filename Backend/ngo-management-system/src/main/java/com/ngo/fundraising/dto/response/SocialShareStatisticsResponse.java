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
public class SocialShareStatisticsResponse {

    private Long campaignId;

    private long shareCount;

    private LocalDateTime lastSharedDate;

    private int platformsConfigured;
}
