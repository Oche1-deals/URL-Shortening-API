package com.raphael.urlshortener.service.impl;

import com.raphael.urlshortener.dto.request.CreateShortUrlRequest;
import com.raphael.urlshortener.dto.request.UpdateShortUrlRequest;
import com.raphael.urlshortener.dto.response.ShortUrlResponse;
import com.raphael.urlshortener.dto.response.UrlStatisticsResponse;
import com.raphael.urlshortener.repository.UrlRepository;
import com.raphael.urlshortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.raphael.urlshortener.entity.Url;
import com.raphael.urlshortener.util.ShortCodeGenerator;
import com.raphael.urlshortener.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    @Override
    public ShortUrlResponse createShortUrl(CreateShortUrlRequest request) {

        Url url = new Url();

        url.setOriginalUrl(request.getUrl());
        url.setShortCode(generateUniqueShortCode());

        Url savedUrl = urlRepository.save(url);

        return mapToResponse(savedUrl);
    }

    @Override
    public ShortUrlResponse getShortUrl(String shortCode) {

        Url url = findUrlByShortCode(shortCode);

        url.setAccessCount(url.getAccessCount() + 1);

        Url updatedUrl = urlRepository.save(url);

        return mapToResponse(updatedUrl);
    }

    @Override
    public ShortUrlResponse updateShortUrl(String shortCode,
                                           UpdateShortUrlRequest request) {

        Url url = findUrlByShortCode(shortCode);

        url.setOriginalUrl(request.getUrl());

        Url updatedUrl = urlRepository.save(url);

        return mapToResponse(updatedUrl);
    }

    @Override
    public void deleteShortUrl(String shortCode) {

        Url url = findUrlByShortCode(shortCode);

        urlRepository.delete(url);
    }

    @Override
    public UrlStatisticsResponse getStatistics(String shortCode) {

        Url url = findUrlByShortCode(shortCode);

        return mapToStatisticsResponse(url);
    }

    @Override
    public String redirectToOriginalUrl(String shortCode) {

        Url url = findUrlByShortCode(shortCode);

        url.setAccessCount(url.getAccessCount() + 1);

        urlRepository.save(url);

        return url.getOriginalUrl();
    }


    private ShortUrlResponse mapToResponse(Url url){
        return ShortUrlResponse.builder()
                .id(url.getId())
                .url(url.getOriginalUrl())
                .shortCode(url.getShortCode())
                .createdAt(url.getCreatedAt())
                .updatedAt(url.getUpdatedAt())
                .build();
    }

    private Url findUrlByShortCode(String shortCode) {

        return urlRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Short URL not found."));
    }

    private UrlStatisticsResponse mapToStatisticsResponse(Url url) {

        return UrlStatisticsResponse.builder()
                .id(url.getId())
                .url(url.getOriginalUrl())
                .shortCode(url.getShortCode())
                .createdAt(url.getCreatedAt())
                .updatedAt(url.getUpdatedAt())
                .accessCount(url.getAccessCount())
                .build();
    }
    private String generateUniqueShortCode() {

        String shortCode;

        do {
            shortCode = ShortCodeGenerator.generateShortCode();
        } while (urlRepository.existsByShortCode(shortCode));

        return shortCode;
    }
}