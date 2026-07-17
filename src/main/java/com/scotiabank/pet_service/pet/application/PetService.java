package com.scotiabank.pet_service.pet.application;

import com.scotiabank.pet_service.infrastructure.petstore.PetStorePet;
import com.scotiabank.pet_service.pet.api.dto.CreatedPetRequest;
import com.scotiabank.pet_service.pet.api.dto.CreatedPetResponse;
import com.scotiabank.pet_service.pet.api.dto.PetResponse;
import com.scotiabank.pet_service.pet.application.port.PetStorePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PetService {

    private static final Logger log =
            LoggerFactory.getLogger(PetService.class);

    private final PetStorePort petStorePort;
    private final Clock clock;

    public PetService(
            PetStorePort petStorePort,
            Clock clock
    ){
        this.petStorePort = petStorePort;
        this.clock = clock;
    }

    public PetResponse findById(long petId) {

        var externalPet = petStorePort.findById(petId);

        var response = new PetResponse(
                externalPet.id(),
                externalPet.name(),
                externalPet.status()
        );

        log.atInfo()
                .addKeyValue("petId", response.id())
                .addKeyValue("petName", response.name())
                .addKeyValue("petStatus", response.status())
                .log("Pet found correctly :) ");

        return response;

    }

    public CreatedPetResponse create (CreatedPetRequest request){

        var externalRequest = PetStorePet.from(request);
        var storedPet = petStorePort.create(externalRequest);

        var response =  new CreatedPetResponse(
                UUID.randomUUID(),
                OffsetDateTime.now(clock),
                true,
                Optional.ofNullable(storedPet.name())
                        .orElse(request.name())
        );

        log.atInfo()
                .addKeyValue("transactionId", response.transactionId())
                .addKeyValue("petName", response.name())
                .addKeyValue("dateCreated", response.dateCreated())
                .log("Pet created correctly :) ");

        return response;
    }
}
