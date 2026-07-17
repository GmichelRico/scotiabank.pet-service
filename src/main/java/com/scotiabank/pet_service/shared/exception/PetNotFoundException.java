package com.scotiabank.pet_service.shared.exception;

public class PetNotFoundException extends RuntimeException {

    public PetNotFoundException(long petId) {
        super("Pet with ID " + petId + " not found. :( ");
    }
}
