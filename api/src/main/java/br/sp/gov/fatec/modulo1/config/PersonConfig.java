package br.sp.gov.fatec.modulo1.config;

import br.sp.gov.fatec.modulo1.repositories.PersonRepository;
import br.sp.gov.fatec.modulo1.services.Logger;
import br.sp.gov.fatec.modulo1.services.PersonService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersonConfig {
    @Bean
    public PersonService personService(PersonRepository personRepository, Logger logger) {
        return new PersonService(personRepository, logger);
    }
}
