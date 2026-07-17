package com.scotiabank.pet_service.infrastructure.petstore;

import com.scotiabank.pet_service.pet.application.port.PetStorePort;
import com.scotiabank.pet_service.shared.exception.PetNotFoundException;
import com.scotiabank.pet_service.shared.exception.PetStoreException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.Objects;

@Component
public class PetStoreClient implements PetStorePort {

    private final RestClient restClient;

    public PetStoreClient(
            @Qualifier("petStoreRestClient")
            RestClient restClient
    ){
        this.restClient = restClient;
    }

    @Override
    public PetStorePet findById(long petId) {
        try {
            var response = restClient
                    .get()
                    .uri("/pet/{petId}", petId)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(PetStorePet.class);

            return Objects.requireNonNull(
                    response,
                    "Response body is null"
            );
        } catch (HttpClientErrorException.NotFound exception){
            throw new PetNotFoundException(petId);

        } catch (RestClientResponseException exception){
            throw new PetStoreException(
                    "Error while consult the PetStore API: ",
                    exception.getStatusCode().value(),
                    exception
            );
        } catch (RestClientException exception){
            throw new PetStoreException(
                    "Cannot connect to the PetStore API: ",
                    null,
                    exception
            );
        }
    }

    @Override
    public PetStorePet create(PetStorePet pet){
        try{

            var response = restClient
                    .post()
                    .uri("/pet")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(pet)
                    .retrieve()
                    .body(PetStorePet.class);

            return Objects.requireNonNull(
                    response,
                    "Response body is null / PetStore API did not return a valid response"
            );
        } catch (RestClientResponseException exception){
            throw new PetStoreException(
                    "PetStore Api rejected the creation Pet : ",
                    exception.getStatusCode().value(),
                    exception
            );
        } catch (RestClientException exception){
            throw new PetStoreException(
                    "Cannot connect to the PetStore API: ",
                    null,
                    exception
            );

        }
    }
}
