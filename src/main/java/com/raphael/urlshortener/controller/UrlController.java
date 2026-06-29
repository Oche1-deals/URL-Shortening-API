package com.raphael.urlshortener.controller;

import com.raphael.urlshortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.raphael.urlshortener.dto.request.CreateShortUrlRequest;
import com.raphael.urlshortener.dto.request.UpdateShortUrlRequest;
import com.raphael.urlshortener.dto.response.ShortUrlResponse;
import com.raphael.urlshortener.dto.response.UrlStatisticsResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "URL Shortener",
        description = "REST API for creating and managing shortened URLs"
)
@RestController
@RequestMapping("/shorten")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @Operation(summary = "Create a new short URL")
    @PostMapping
    public ResponseEntity<ShortUrlResponse> createShortUrl(
            @Valid @RequestBody CreateShortUrlRequest request) {

        ShortUrlResponse response = urlService.createShortUrl(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Retrieve original URL")
    @GetMapping("/{shortCode}")
    public ResponseEntity<ShortUrlResponse> getShortUrl(
            @PathVariable String shortCode) {

        ShortUrlResponse response = urlService.getShortUrl(shortCode);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing short URL")
    @PutMapping("/{shortCode}")
    public ResponseEntity<ShortUrlResponse> updateShortUrl(
            @PathVariable String shortCode,
            @Valid @RequestBody UpdateShortUrlRequest request) {

        ShortUrlResponse response =
                urlService.updateShortUrl(shortCode, request);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a short URL")
    @DeleteMapping("/{shortCode}")
    public ResponseEntity<Void> deleteShortUrl(
            @PathVariable String shortCode) {

        urlService.deleteShortUrl(shortCode);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Retrieve URL statistics")
    @GetMapping("/{shortCode}/stats")
    public ResponseEntity<UrlStatisticsResponse> getStatistics(
            @PathVariable String shortCode) {

        UrlStatisticsResponse response =
                urlService.getStatistics(shortCode);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode}/redirect")
    public ResponseEntity<Void> redirectToOriginalUrl(
            @PathVariable String shortCode) {

        String originalUrl = urlService.redirectToOriginalUrl(shortCode);

        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Location", originalUrl)
                .build();
    }
}