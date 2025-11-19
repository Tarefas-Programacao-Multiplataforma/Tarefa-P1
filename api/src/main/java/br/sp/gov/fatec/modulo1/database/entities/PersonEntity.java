package br.sp.gov.fatec.modulo1.database.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "persons")
@SQLDelete(sql = "UPDATE persons SET PERSON_ACTIVE = false WHERE PERSON_ID = ?")
@SQLRestriction("PERSON_ACTIVE = true")
public class PersonEntity {
    @Id
    @Column(name = "PERSON_ID")
    private UUID id;

    @Column(name = "PERSON_NAME", nullable = false)
    private String name;

    @Column(name = "PERSON_BIRTH_DATE", nullable = false)
    private LocalDate birthDate;

    @Column(name = "PERSON_ACTIVE", nullable = false)
    private boolean active;

    public PersonEntity(UUID id, String name, LocalDate birthDate, boolean active) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.active = active;
    }

    public PersonEntity() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
