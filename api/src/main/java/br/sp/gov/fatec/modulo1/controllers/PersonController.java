package br.sp.gov.fatec.modulo1.controllers;

import br.sp.gov.fatec.modulo1.dtos.CreatePersonDto;
import br.sp.gov.fatec.modulo1.dtos.PersonDto;
import br.sp.gov.fatec.modulo1.entities.Person;
import br.sp.gov.fatec.modulo1.services.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
public class PersonController {
    private final PersonService personService;

    public PersonController(
            PersonService personService
    ) {
        this.personService = personService;
    }

    @GetMapping
    public ResponseEntity<List<PersonDto>> listAll(
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return ResponseEntity.ok(personService
                .getAllPersons(offset, limit)
                .stream().map(person ->
                        new PersonDto(
                                person.id().toString(),
                                person.name(),
                                person.birthDate()
                        )
                ).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getById(@PathVariable String id) {
        return personService.getPersonById(id)
                .map(person ->
                        ResponseEntity.ok(new PersonDto(
                                person.id().toString(),
                                person.name(),
                                person.birthDate()
                        ))
                ).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PersonDto> create(@Valid @RequestBody CreatePersonDto dto) {
        Person person = personService.createPerson(
                dto.name(),
                dto.birthDate()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(new PersonDto(
                person.id().toString(),
                person.name(),
                person.birthDate()
        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDto> update(
            @PathVariable String id,
            @Valid @RequestBody PersonDto personDto
    ) {
        Person person = personService.updatePerson(id, personDto.name(), personDto.birthDate());
        return ResponseEntity.ok(new PersonDto(
                person.id().toString(),
                person.name(),
                person.birthDate()
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
}
