package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:postgresql://dpg-d8u8rftaeets738ns92g-a.oregon-postgres.render.com:5432/biblioteca_4u15";

    private static final String USER = "biblioteca_4u15_user";

    private static final String PASSWORD = "h5TNcFjF2PCHHDcjUXp24mudPsdMfaUY";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}