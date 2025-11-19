package br.sp.gov.fatec.modulo1.services;

import br.sp.gov.fatec.modulo1.entities.Person;
import br.sp.gov.fatec.modulo1.models.Page;
import br.sp.gov.fatec.modulo1.repositories.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PersonService {
    private final PersonRepository personRepository;
    private final Logger logger;

    public PersonService(PersonRepository personRepository, Logger logger) {
        this.personRepository = personRepository;
        this.logger = logger;
    }

    public Person createPerson(String name, LocalDate birthDate) {
        logger.info("Creating person name={}, birthDate={}", name, birthDate);
        if (birthDate.isAfter(LocalDate.now())) {
            logger.warn("Attempt to create person with future birthDate={}", birthDate);
            throw new IllegalArgumentException("Birth date cannot be in the future.");
        }

        Person person = new Person(UUID.randomUUID(), name, birthDate);
        Person saved = personRepository.save(person);
        logger.debug("Person created with id={}", saved.id());
        return saved;
    }

    public List<Person> getAllPersons(int offset, int limit) {
        logger.debug("Listing persons offset={}, limit={}", offset, limit);
        Page page = new Page(offset, limit);
        List<Person> result = personRepository.findAll(page);
        logger.info("Listed {} persons (offset={}, limit={})", result.size(), offset, limit);
        return result;
    }

    public Optional<Person> getPersonById(String id) {
        logger.debug("Retrieving person by id={}", id);
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid UUID provided for getPersonById: {}", id, e);
            throw e;
        }
        Optional<Person> person = personRepository.findById(uuid);
        if (person.isPresent()) {
            logger.info("Person found id={}", id);
        } else {
            logger.info("Person not found id={}", id);
        }
        return person;
    }

    public Person updatePerson(String id, String name, LocalDate birthDate) {
        logger.info("Updating person id={}, name={}, birthDate={}", id, name, birthDate);
        if (birthDate.isAfter(LocalDate.now())) {
            logger.warn("Attempt to update person with future birthDate={}", birthDate);
            throw new IllegalArgumentException("Birth date cannot be in the future.");
        }

        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid UUID provided for updatePerson: {}", id, e);
            throw e;
        }
        Person updatedPerson = new Person(uuid, name, birthDate);
        Person saved = personRepository.save(updatedPerson);
        logger.debug("Person updated id={}", saved.id());
        return saved;
    }

    public boolean deletePerson(String id) {
        logger.info("Deleting person id={}", id);
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid UUID provided for deletePerson: {}", id, e);
            throw e;
        }
        Optional<Person> person = personRepository.findById(uuid);
        if (person.isEmpty()) {
            logger.warn("Person to delete not found id={}", id);
            return false;
        }
        personRepository.deleteById(uuid);
        logger.info("Person deleted id={}", id);
        return true;
    }
}
