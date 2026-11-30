package org.academy.validations;

import org.academy.entity.Person;

public class PersonValidation {

    public static void validate(Person person) {

        if (person.getUsername() == null
                || person.getUsername().isBlank()) {
            throw new RuntimeException("Логин пустой");
        }

        if (person.getPassword() == null
                || person.getPassword().length() < 4) {
            throw new RuntimeException("Password should have at least 4 characters");
        }

        if (person.getEmail() == null
                || !person.getEmail().contains("@")) {
            throw new RuntimeException("Incorrect email");
        }
    }
}
