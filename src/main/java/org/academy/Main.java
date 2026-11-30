package org.academy;

import org.academy.controller.PersonController;
import org.academy.controller.WelcomeController;
import org.academy.repository.PersonCrudRepository;
import org.academy.service.PersonService;
import org.academy.service.impl.PersonServiceImp;

public class Main {

    public static void main(String[] args) {

        PersonCrudRepository repository = new PersonCrudRepository();

        PersonService service = new PersonServiceImp(repository);

        PersonController controller = new PersonController(service);

        WelcomeController welcomeController = new WelcomeController(controller);

        welcomeController.start();
    }
}