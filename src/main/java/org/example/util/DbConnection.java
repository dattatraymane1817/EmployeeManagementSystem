package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static Connection connection=null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("org.postgresql.Driver");

                connection = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/Project",
                        "postgres",
                        "root"
                );

            } catch (Exception e) {
                throw new RuntimeException("Unable to connect to DB", e);
            }
        }
        return connection;
    }
}
