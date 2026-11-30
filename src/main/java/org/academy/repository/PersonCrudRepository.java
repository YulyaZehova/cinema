package org.academy.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.academy.entity.Person;
import org.academy.util.ConnectionManager;

public class PersonCrudRepository
        implements CrudRepository<Person, Integer> {

    private static final String CREATE_PERSON_SQL = """
            INSERT INTO person
            (username,password,email)
            VALUES (?,?,?)
            """;

    private static final String GET_ALL_PEOPLE_SQL = "SELECT * FROM person";

    private static final String GET_BY_ID_SQL = "SELECT * FROM person WHERE id=?";

    @Override
    public boolean create(Person person) {

        try (Connection connection = ConnectionManager.open()) {

            PreparedStatement statement = connection.prepareStatement(
                    CREATE_PERSON_SQL);

            statement.setString(1,
                    person.getUsername());

            statement.setString(2,
                    person.getPassword());

            statement.setString(3,
                    person.getEmail());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Person getById(Integer personId) {

        try (Connection connection = ConnectionManager.open()) {

            PreparedStatement statement = connection.prepareStatement(
                    GET_BY_ID_SQL);

            statement.setInt(1, personId);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                Integer id = result.getInt("id");

                String username = result.getString("username");

                String email = result.getString("email");

                return new Person(
                        id,
                        username,
                        email);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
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

                Person person = new Person(
                        id,
                        username,
                        email);

                people.add(person);
            }

            return people;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Person update(Person person) {
        return null;
    }

    @Override
    public Person delete(Integer personId) {
        return null;
    }
}
