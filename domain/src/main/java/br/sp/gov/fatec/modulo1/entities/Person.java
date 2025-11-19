package br.sp.gov.fatec.modulo1.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record Person(
        UUID id,
        String name,
        LocalDate birthDate
) {
}
