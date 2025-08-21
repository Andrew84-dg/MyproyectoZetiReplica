package com.zeti.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/zeti_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Ronny5050"; // cambia si tienes clave

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
