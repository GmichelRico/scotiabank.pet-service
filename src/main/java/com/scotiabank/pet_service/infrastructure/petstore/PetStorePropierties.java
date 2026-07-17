package com.scotiabank.pet_service.infrastructure.petstore;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.net.URI;
import java.time.Duration;

@Validated
@ConfigurationProperties(prefix = "clients.petstore")
public record PetStorePropierties(
        @NotNull URI baseUrl,
        @NotNull Duration connectionTimeout,
        @NotNull Duration readTimeout
        ) {

}
