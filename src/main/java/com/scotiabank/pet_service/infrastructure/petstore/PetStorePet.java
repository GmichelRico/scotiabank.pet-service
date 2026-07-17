package com.scotiabank.pet_service.infrastructure.petstore;

import com.scotiabank.pet_service.pet.api.dto.CreatedPetRequest;

import java.util.List;

public record PetStorePet(
        Long id,
        String name,
        com.scotiabank.pet_service.domain.PetStatus status,
        List<String> photoUrls
) {

    public PetStorePet{
        photoUrls = photoUrls == null
                ? List.of()
                : List.copyOf(photoUrls);
    }

    public static PetStorePet from(CreatedPetRequest request){
        return new PetStorePet(
                request.id(),
                request.name(),
                request.status(),
                List.of()
        );
    }
}
