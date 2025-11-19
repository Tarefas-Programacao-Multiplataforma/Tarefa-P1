package br.sp.gov.fatec.modulo1.database.repositories.impl;

import br.sp.gov.fatec.modulo1.database.entities.PersonEntity;
import br.sp.gov.fatec.modulo1.database.repositories.jpa.PersonRepositoryJpa;
import br.sp.gov.fatec.modulo1.entities.Person;
import br.sp.gov.fatec.modulo1.models.Page;
import br.sp.gov.fatec.modulo1.repositories.PersonRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class PersonRepositoryImpl implements PersonRepository {
    private final PersonRepositoryJpa repositoryJpa;
    public PersonRepositoryImpl(PersonRepositoryJpa repositoryJpa) {
        this.repositoryJpa = repositoryJpa;
    }

    @Override
    public Optional<Person> findById(UUID id) {
        return  repositoryJpa.findById(id).map(entity ->
                new Person(
                        entity.getId(),
                        entity.getName(),
                        entity.getBirthDate()
                )
        );
    }

    @Override
    public List<Person> findAll(Page page) {
        Pageable pageable = PageRequest.of(page.offset() / page.limit(), page.limit());
        return repositoryJpa.findAll(pageable).stream().map(entity ->
                new Person(
                        entity.getId(),
                        entity.getName(),
                        entity.getBirthDate()
                )
        ).toList();
    }

    @Override
    public Person save(Person person) {
        var entity = new PersonEntity(
                person.id(),
                person.name(),
                person.birthDate(),
                true
        );

        var savedEntity = repositoryJpa.save(entity);

        return new Person(
                savedEntity.getId(),
                savedEntity.getName(),
                savedEntity.getBirthDate()
        );
    }

    @Override
    public void deleteById(UUID id) {
        repositoryJpa.deleteById(id);
    }
}
