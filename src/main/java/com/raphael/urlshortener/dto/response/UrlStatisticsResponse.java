package com.raphael.urlshortener.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class UrlStatisticsResponse {

    private Long id;

    private String url;

    private String shortCode;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long accessCount;

}