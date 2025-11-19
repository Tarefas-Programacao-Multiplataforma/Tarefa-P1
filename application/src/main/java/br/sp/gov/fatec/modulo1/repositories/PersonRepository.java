package br.sp.gov.fatec.modulo1.repositories;

import br.sp.gov.fatec.modulo1.entities.Person;
import br.sp.gov.fatec.modulo1.models.Page;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonRepository {
    Optional<Person> findById(UUID id);
    List<Person> findAll(Page page);
    Person save(Person person);
    void deleteById(UUID id);
}
