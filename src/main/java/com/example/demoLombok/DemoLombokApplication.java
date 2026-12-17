package com.example.demoLombok;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// 3.1 JDBC
@SpringBootApplication
public class DemoLombokApplication {
    public static void main(String[] args) throws Exception {
        SpringApplication.run(DemoLombokApplication.class, args);

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String dbid = "c##sisait";
        String password = "sisait1234";

        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection connection =
                DriverManager.getConnection(url, dbid, password);
        PreparedStatement preparedStatement =
                connection.prepareStatement("SELECT * FROM member");
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            var user = new Member(
                    resultSet.getLong("id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getInt("age"));
            System.out.println(user);
        }
        connection.close();
    }
}
