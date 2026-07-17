package com.scotiabank.pet_service.pet.api.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreatedPetResponse(
        UUID transactionId,
        OffsetDateTime dateCreated,
        boolean status,
        String name
) {
}
