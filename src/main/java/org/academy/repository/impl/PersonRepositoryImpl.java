package org.academy.repository.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.academy.entity.Person;
import org.academy.util.ConnectionManager;

public class PersonRepositoryImpl {

    private static final String CREATE_PERSON_SQL = "INSERT INTO person (username,password,email) VALUES (?,?,?)";

    private static final String GET_ALL_PEOPLE_SQL = "SELECT * FROM person";

    private static final String GET_PERSON_BY_ID_SQL = "SELECT * FROM person WHERE id = ?";

    public boolean create(Person person) {

        try (Connection connection = ConnectionManager.open()) {

            PreparedStatement statement = connection.prepareStatement(CREATE_PERSON_SQL);

            statement.setString(1, person.getUsername());
            statement.setString(2, person.getPassword());
            statement.setString(3, person.getEmail());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Person getByUsername(String username) {
        return null;
    }

    public Person deleteByUsername(String username) {
        return null;
    }

    public Person getById(Integer personId) {

        try (Connection connection = ConnectionManager.open()) {

            PreparedStatement statement = connection.prepareStatement(
                    GET_PERSON_BY_ID_SQL);

            statement.setInt(1, personId);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                Integer id = result.getInt("id");
                String user = result.getString("username");
                String email = result.getString("email");

                return new Person(id, user, email);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Person> getAll() {

        try (Connection connection = ConnectionManager.open()) {

            List<Person> people = new ArrayList<>();

            PreparedStatement statement = connection.prepareStatement(
                    GET_ALL_PEOPLE_SQL);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Integer id = result.getInt("id");

                String username = result.getString("username");

                String email = result.getString("email");

                Person person = new Person(id,
                        username,
                        email);

                people.add(person);
            }

            return people;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Person update(Person entity) {
        return null;
    }

    public Person delete(Integer personId) {
        return null;
    }
}