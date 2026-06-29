package com.raphael.urlshortener.service;

import com.raphael.urlshortener.dto.request.CreateShortUrlRequest;
import com.raphael.urlshortener.dto.request.UpdateShortUrlRequest;
import com.raphael.urlshortener.dto.response.ShortUrlResponse;
import com.raphael.urlshortener.dto.response.UrlStatisticsResponse;

public interface UrlService {

    ShortUrlResponse createShortUrl(CreateShortUrlRequest request);

    ShortUrlResponse getShortUrl(String shortCode);

    ShortUrlResponse updateShortUrl(String shortCode,
                                    UpdateShortUrlRequest request);

    void deleteShortUrl(String shortCode);

    UrlStatisticsResponse getStatistics(String shortCode);
    String redirectToOriginalUrl(String shortCode);

}