package com.raphael.urlshortener.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI urlShortenerOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("URL Shortener API")
                        .description("""
                                A RESTful API for creating, managing,
                                updating and tracking shortened URLs.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Raphael Odoh")
                                .email("odohraphaeloche11@gmail.com.com"))
                        .license(new License()
                                .name("MIT License")));
    }

}