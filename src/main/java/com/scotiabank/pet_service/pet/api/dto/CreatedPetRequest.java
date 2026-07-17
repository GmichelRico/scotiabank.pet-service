package com.scotiabank.pet_service.pet.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreatedPetRequest(
        @NotNull(message = "Pet ID cannot be null")
        @Positive(message = "Pet ID must be a positive number / greater than zero")
        Long id,

        @NotBlank(message = "Pet name cannot be blank / empty")
        @Size(max = 100, message = "Pet name cannot exceed 100 characters")
        String name,

        com.scotiabank.pet_service.domain.PetStatus status
) {
}
