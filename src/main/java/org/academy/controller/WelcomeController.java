package org.academy.controller;

import java.util.Scanner;

public class WelcomeController {

    private static final String WELCOME = """
            1. Enter
            2. Registration
            0. Exit
            """;

    private static final String STEP_1 = "1";
    private static final String STEP_2 = "2";
    private static final String STEP_0 = "0";

    private final Scanner scanner = new Scanner(System.in);
    private final PersonController personController;

    public WelcomeController(PersonController personController) {
        this.personController = personController;
    }

    public void start() {

        System.out.println(WELCOME);

        String step = scanner.nextLine();

        if (STEP_1.equals(step)) {
            System.out.println("Enter menu");
        }

        if (STEP_2.equals(step)) {
            personController.create();
        }

        if (STEP_0.equals(step)) {
            System.out.println("Exit");
        }
    }
}
