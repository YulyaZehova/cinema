package org.academy.service.impl;

import org.academy.entity.Person;
import org.academy.repository.PersonCrudRepository;
import org.academy.service.PersonService;
import org.academy.validations.PersonValidation;

public class PersonServiceImp
        implements PersonService {

    private final PersonCrudRepository personRepository;

    public PersonServiceImp(
            PersonCrudRepository personRepository) {

        this.personRepository = personRepository;
    }

    @Override
    public void create(Person person) {

        PersonValidation.validate(person);

        boolean isCreated =
                personRepository.create(person);

        if (!isCreated) {
            throw new RuntimeException(
                    "User is not created"
            );
        }
    }
}