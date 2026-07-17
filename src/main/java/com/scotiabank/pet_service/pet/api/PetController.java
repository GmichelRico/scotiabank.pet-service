package com.scotiabank.pet_service.pet.api;

import com.scotiabank.pet_service.pet.api.dto.CreatedPetRequest;
import com.scotiabank.pet_service.pet.api.dto.CreatedPetResponse;
import com.scotiabank.pet_service.pet.api.dto.PetResponse;
import com.scotiabank.pet_service.pet.application.PetService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pets")
@Validated
public class PetController {

    private final PetService petService;

    public PetController(PetService petService){
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetResponse> findById(
            @PathVariable
            @Positive(message = "Pet ID must be a positive number / greater than zero")
            long petId
    ){
        return ResponseEntity.ok(petService.findById(petId));
    }

    @PostMapping
    public ResponseEntity<CreatedPetResponse> create(
            @Valid
            @RequestBody
            CreatedPetRequest request
    ){
        var response = petService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
