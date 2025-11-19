package br.sp.gov.fatec.modulo1.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record PersonDto(
        @NotBlank(message = "Id is required")
        String id,

        @NotBlank(message = "Name is required")
        String name,

        @NotNull(message = "Birth date is required")
        @PastOrPresent(message = "Birth date cannot be in the future")
        LocalDate birthDate
) {
}
