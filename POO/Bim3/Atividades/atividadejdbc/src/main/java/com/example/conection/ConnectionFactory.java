package com.example.conection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por fornecer conexões com o banco de dados.
 */
public class ConnectionFactory {

    // Ajuste conforme seu ambiente
    private static final String URL =
            "jdbc:mysql://localhost:3306/db_exemplo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private ConnectionFactory() {
        // Construtor privado para evitar instâncias
    }

    /**
     * Obtém uma conexão com o banco de dados.
     *
     * @return conexão ativa
     * @throws SQLException se não for possível conectar
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
