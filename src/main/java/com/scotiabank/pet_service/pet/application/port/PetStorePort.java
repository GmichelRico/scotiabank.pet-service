package com.scotiabank.pet_service.pet.application.port;

import com.scotiabank.pet_service.infrastructure.petstore.PetStorePet;

public interface PetStorePort {

    PetStorePet findById(long petId);
    PetStorePet create(PetStorePet pet);

}
