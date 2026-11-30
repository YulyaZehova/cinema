package org.academy.controller;

import java.util.Scanner;

import org.academy.entity.Person;
import org.academy.service.PersonService;

public class PersonController {

    private final Scanner scanner = new Scanner(System.in);

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    public void create() {

        System.out.print("Enter Login: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter e-mail: ");
        String email = scanner.nextLine();

        Person person = new Person(username, password, email);

        personService.create(person);
    }
}