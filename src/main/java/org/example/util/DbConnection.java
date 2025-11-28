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
                        "jdbc:postgresql://172.16.1.195:5331/dbdemo",
                        "dbuser",
                        "yF2awnXt"
                );

            } catch (Exception e) {
                throw new RuntimeException("Unable to connect to DB", e);
            }
        }
        return connection;
    }
}
