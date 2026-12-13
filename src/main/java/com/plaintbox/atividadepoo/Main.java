package com.plaintbox.atividadepoo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Conexao.criarTabela();

        SistemaDeCadastro sistema = new SistemaDeCadastro();

        int opcao = -1;

        do {
            System.out.println("\n===== SISTEMA DE CADASTRO =====");
            System.out.println("1 - Cadastrar pessoa pública");
            System.out.println("2 - Cadastrar pessoa administrativa");
            System.out.println("3 - Listar pessoas");
            System.out.println("4 - Buscar por nome");
            System.out.println("5 - Buscar por matrícula");
            System.out.println("6 - Atualizar cadastro");
            System.out.println("7 - Excluir cadastro");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                    case 2:

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Matrícula: ");
                        String matricula = scanner.nextLine();

                        if (opcao == 1) {
                            sistema.cadastrarPessoa(
                                new PessoaPublica(nome, matricula)
                            );
                        } else {
                            sistema.cadastrarPessoa(
                                new PessoaAdministrativa(nome, matricula)
                            );
                        }

                        break;

                    case 3:
                        sistema.Listar();
                        break;

                    case 4:

                        System.out.print("Digite o nome: ");
                        sistema.buscarPorNome(scanner.nextLine());

                        break;

                    case 5:

                        System.out.print("Digite a matrícula: ");
                        sistema.buscarPorMatricula(scanner.nextLine());

                        break;

                    case 6:

                        System.out.print("Digite o ID da pessoa: ");
                        Long idAtualizar =
                                Long.parseLong(scanner.nextLine());

                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine();

                        System.out.print("Nova matrícula: ");
                        String novaMatricula = scanner.nextLine();

                        System.out.println("1 - Pessoa Pública");
                        System.out.println("2 - Pessoa Administrativa");
                        System.out.print("Novo tipo: ");

                        int tipo = Integer.parseInt(scanner.nextLine());

                        sistema.atualizarPessoa(
                            idAtualizar,
                            novoNome,
                            novaMatricula,
                            tipo
                        );

                        break;

                    case 7:

                        System.out.print("Digite o ID para excluir: ");
                        Long idExcluir =
                                Long.parseLong(scanner.nextLine());

                        sistema.excluirPessoa(idExcluir);

                        break;

                    case 0:

                        System.out.println("Encerrando o sistema...");
                        break;

                    default:

                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Digite um número válido!");
                opcao = -1;

            }
        } while (opcao != 0);

        scanner.close();
    }
}
