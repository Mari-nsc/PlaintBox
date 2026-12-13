package com.plaintbox.atividadepoo;

import java.util.List;

public class SistemaDeCadastro {

    private final PessoaDAO dao;

    public SistemaDeCadastro() {
        this.dao = new PessoaDAO();
    }

    public void cadastrarPessoa(Pessoa pessoa) {
        dao.inserir(pessoa);
    }
    public void Listar() {

        List<Pessoa> pessoas = dao.listar();

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }

        for (Pessoa pessoa : pessoas) {
            System.out.println("ID: " + pessoa.getId());
            pessoa.SeApresentar();
            System.out.println("----------------------");
        }
    }
    public void buscarPorNome(String nome) {

        boolean encontrada = false;

        for (Pessoa pessoa : dao.listar()) {

            if (pessoa.getNome().equalsIgnoreCase(nome)) {
                System.out.println("ID: " + pessoa.getId());
                pessoa.SeApresentar();
                encontrada = true;
            }
        }

        if (!encontrada) {
            System.out.println("Pessoa não encontrada.");
        }
    }
    public void buscarPorMatricula(String matricula) {

        Pessoa pessoa = dao.buscarPorMatricula(matricula);

        if (pessoa != null) {
            System.out.println("ID: " + pessoa.getId());
            pessoa.SeApresentar();
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }
    public void atualizarPessoa(Long id, String nome,
                                String matricula, int tipo) {

        Pessoa pessoaExistente = dao.buscarPorId(id);

        if (pessoaExistente == null) {
            System.out.println("Pessoa não encontrada.");
            return;
        }

        Pessoa pessoaAtualizada;

        if (tipo == 1) {
            pessoaAtualizada = new PessoaPublica(nome, matricula);
        } else if (tipo == 2) {
            pessoaAtualizada = new PessoaAdministrativa(nome, matricula);
        } else {
            System.out.println("Tipo inválido.");
            return;
        }

        pessoaAtualizada.setId(id);

        if (dao.atualizar(pessoaAtualizada)) {
            System.out.println("Cadastro atualizado com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar.");
        }
    }
    public void excluirPessoa(Long id) {

        if (dao.excluir(id)) {
            System.out.println("Pessoa excluída com sucesso!");
        } else {
            System.out.println("Pessoa não encontrada ou erro ao excluir.");
        }
    }
}
