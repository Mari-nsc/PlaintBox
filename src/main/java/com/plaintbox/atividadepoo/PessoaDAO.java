package com.plaintbox.atividadepoo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {

    // CREATE - Inserir pessoa
    public void inserir(Pessoa pessoa) {

        String sql = "INSERT INTO pessoas (nome, matricula, tipo) VALUES (?, ?, ?)";

        String tipo = pessoa instanceof PessoaPublica
                ? "PUBLICA" : "ADMINISTRATIVA";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getMatricula());
            stmt.setString(3, tipo);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pessoa.setId(rs.getLong(1));
                }
            }

            System.out.println("Pessoa cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }
    public List<Pessoa> listar() {

        List<Pessoa> pessoas = new ArrayList<>();

        String sql = "SELECT * FROM pessoas";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pessoas.add(mapearPessoa(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return pessoas;
    }
    public Pessoa buscarPorMatricula(String matricula) {

        String sql = "SELECT * FROM pessoas WHERE matricula = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, matricula);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPessoa(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }

        return null;
    }
    public Pessoa buscarPorId(Long id) {

        String sql = "SELECT * FROM pessoas WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPessoa(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }

        return null;
    }
    public boolean atualizar(Pessoa pessoa) {

        String sql = "UPDATE pessoas SET nome = ?, matricula = ?, tipo = ? WHERE id = ?";

        String tipo = pessoa instanceof PessoaPublica
                ? "PUBLICA" : "ADMINISTRATIVA";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getMatricula());
            stmt.setString(3, tipo);
            stmt.setLong(4, pessoa.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }
    public boolean excluir(Long id) {

        String sql = "DELETE FROM pessoas WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
            return false;
        }
    }
    private Pessoa mapearPessoa(ResultSet rs) throws SQLException {

        String nome = rs.getString("nome");
        String matricula = rs.getString("matricula");
        String tipo = rs.getString("tipo");

        Pessoa pessoa;

        if ("PUBLICA".equals(tipo)) {
            pessoa = new PessoaPublica(nome, matricula);
        } else {
            pessoa = new PessoaAdministrativa(nome, matricula);
        }

        pessoa.setId(rs.getLong("id"));

        return pessoa;
    }
}
