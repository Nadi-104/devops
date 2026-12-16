
package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/";
        String username = "testuser";
        String password = "testtest";

        try (
                Connection connection =
                        DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement()
        ) {
            System.out.println("MySQL connected successfully!");

            ResultSet result = statement.executeQuery("SELECT VERSION()");

            if (result.next()) {
                System.out.println("MySQL Version: " + result.getString(1));
            }

            ResultSet databases = statement.executeQuery("SHOW DATABASES");

            System.out.println("Available databases:");

            while (databases.next()) {
                System.out.println(databases.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
