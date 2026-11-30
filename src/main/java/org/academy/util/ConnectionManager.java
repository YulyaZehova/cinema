package org.academy.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionManager {

        private static final String URL_KEY = "db.url";

        private static final String USERNAME_KEY = "db.username";

        private static final String PASSWORD_KEY = "db.password";

        private static final Properties PROPERTIES = new Properties();

        static {
                try (InputStream input = ConnectionManager.class.getClassLoader()
                                .getResourceAsStream("application.properties")) {
                        PROPERTIES.load(input);
                } catch (Exception e) {
                        throw new RuntimeException("Properties Load Error");
                }
        }

        public static Connection open() throws SQLException {
                return DriverManager.getConnection(
                                PROPERTIES.getProperty(URL_KEY),
                                PROPERTIES.getProperty(USERNAME_KEY),
                                PROPERTIES.getProperty(PASSWORD_KEY));
        }
}