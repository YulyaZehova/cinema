package org.academy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.academy.controller.WelcomeController;
import org.academy.util.ConnectionManager;

public class App {

    public static void main(String[] args) {

        WelcomeController controller = new WelcomeController(null);

        controller.start();
    }
}
