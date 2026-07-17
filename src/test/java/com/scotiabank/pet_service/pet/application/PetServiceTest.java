package com.scotiabank.pet_service.pet.application;


import com.scotiabank.pet_service.pet.api.dto.CreatedPetRequest;
import com.scotiabank.pet_service.pet.application.port.PetStorePort;
import com.scotiabank.pet_service.domain.PetStatus;
import com.scotiabank.pet_service.infrastructure.petstore.PetStorePet;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class PetServiceTest {


    private final PetStorePort petStorePort =
            mock(PetStorePort.class);

    private final Instant fixedInstant =
            Instant.parse("2026-07-16T20:00:00Z");

    private final Clock fixedClock =
            Clock.fixed(fixedInstant, ZoneOffset.UTC);

    private final PetService petService =
            new PetService(petStorePort, fixedClock);

    @Test
    void shouldCreatePetAndGenerateTransactionInformation() {

        // Arrange: preparar los datos de la prueba
        var request = new CreatedPetRequest(
                100L,
                "JavaPet",
                PetStatus.AVAILABLE
        );

        var petSentToPetStore = PetStorePet.from(request);

        var petReturnedByPetStore = new PetStorePet(
                100L,
                "JavaPet",
                PetStatus.AVAILABLE,
                List.of()
        );

        when(petStorePort.create(petSentToPetStore))
                .thenReturn(petReturnedByPetStore);

        // Act: ejecutar el método que queremos probar
        var response = petService.create(request);

        // Assert: comprobar el resultado
        assertThat(response).isNotNull();

        assertThat(response.transactionId())
                .isNotNull();

        assertThat(response.transactionId().version())
                .isEqualTo(4);

        assertThat(response.dateCreated())
                .isEqualTo(
                        OffsetDateTime.ofInstant(
                                fixedInstant,
                                ZoneOffset.UTC
                        )
                );

        assertThat(response.status())
                .isTrue();

        assertThat(response.name())
                .isEqualTo("JavaPet");

        verify(petStorePort)
                .create(petSentToPetStore);
    }
}
