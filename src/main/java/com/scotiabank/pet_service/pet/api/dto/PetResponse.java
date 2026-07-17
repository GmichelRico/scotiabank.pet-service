package com.scotiabank.pet_service.pet.api.dto;


public record PetResponse(
        Long id,
        String name,
        com.scotiabank.pet_service.domain.PetStatus status
) {
}
