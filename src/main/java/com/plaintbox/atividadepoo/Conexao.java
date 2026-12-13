package com.plaintbox.atividadepoo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.Files;
import java.nio.file.Path;

public class Conexao {

    private static final String URL = "jdbc:sqlite:database/pessoas.db";

    public static Connection conectar() throws SQLException {
        try {
            Files.createDirectories(Path.of("database"));
        } catch (Exception e) {
            throw new SQLException("Erro ao criar pasta do banco.", e);
        }

        return DriverManager.getConnection(URL);
    }

    public static void criarTabela() {

        String sql = "CREATE TABLE IF NOT EXISTS pessoas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "matricula TEXT NOT NULL UNIQUE, " +
                "tipo TEXT NOT NULL)";

        try (Connection conexao = conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.execute(sql);

            System.out.println("Banco de dados conectado!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
