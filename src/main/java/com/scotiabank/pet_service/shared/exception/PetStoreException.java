package com.scotiabank.pet_service.shared.exception;

public class PetStoreException extends RuntimeException{

    private final Integer upstreamStatusCode;

    public PetStoreException(
            String message,
            Integer upstreamStatusCode,
            Throwable cause
    ) {
        super(message, cause);
        this.upstreamStatusCode = upstreamStatusCode;
    }

    public Integer getUpstreamStatusCode() {
        return upstreamStatusCode;
    }
}
