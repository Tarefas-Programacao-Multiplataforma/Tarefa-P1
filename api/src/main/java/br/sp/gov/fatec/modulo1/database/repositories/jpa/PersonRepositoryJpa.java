package br.sp.gov.fatec.modulo1.database.repositories.jpa;


import br.sp.gov.fatec.modulo1.database.entities.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PersonRepositoryJpa extends JpaRepository<PersonEntity, UUID> {
}
