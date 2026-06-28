package com.biblioteca;

import com.biblioteca.dao.BibliotecaDAO;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final BibliotecaDAO dao = new BibliotecaDAO();

    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println("\n================================");
            System.out.println("      SISTEMA BIBLIOTECA");
            System.out.println("================================");
            System.out.println("1 - Livros");
            System.out.println("2 - Leitores");
            System.out.println("3 - Empréstimos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {

                case 1:
                    menuLivros();
                    break;

                case 2:
                    menuLeitores();
                    break;

                case 3:
                    menuEmprestimos();
                    break;

                case 0:
                    System.out.println("\nSistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // ==========================
    // MENU LIVROS
    // ==========================

    public static void menuLivros() {

        int op;

        do {

            System.out.println("\n========== LIVROS ==========");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Excluir Livro");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {

                case 1:

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Ano: ");
                    int ano = Integer.parseInt(sc.nextLine());

                    System.out.println("\nCategorias:");
                    dao.listarCategorias();

                    System.out.print("ID da Categoria: ");
                    int categoria = Integer.parseInt(sc.nextLine());

                    System.out.print("Quantidade: ");
                    int quantidade = Integer.parseInt(sc.nextLine());

                    dao.cadastrarLivro(
                            titulo,
                            autor,
                            ano,
                            categoria,
                            quantidade
                    );

                    break;

                case 2:
                    dao.listarLivros();
                    break;

                case 3:

                    dao.listarLivros();

                    System.out.print("\nID do livro: ");

                    dao.excluirLivro(
                            Integer.parseInt(sc.nextLine())
                    );

                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (op != 0);
    }

    // ==========================
    // MENU LEITORES
    // ==========================

    public static void menuLeitores() {

        int op;

        do {

            System.out.println("\n========= LEITORES =========");
            System.out.println("1 - Cadastrar Leitor");
            System.out.println("2 - Listar Leitores");
            System.out.println("3 - Buscar Leitor");
            System.out.println("4 - Atualizar Leitor");
            System.out.println("5 - Excluir Leitor");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    dao.cadastrarLeitor(
                            nome,
                            cpf,
                            email,
                            telefone
                    );

                    break;

                case 2:
                    dao.listarLeitores();
                    break;

                case 3:

                    System.out.print("ID do leitor: ");

                    dao.buscarLeitorPorId(
                            Integer.parseInt(sc.nextLine())
                    );

                    break;

                case 4:

                    System.out.print("ID do leitor: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Novo nome: ");
                    nome = sc.nextLine();

                    System.out.print("Novo email: ");
                    email = sc.nextLine();

                    System.out.print("Novo telefone: ");
                    telefone = sc.nextLine();

                    dao.atualizarLeitor(
                            id,
                            nome,
                            email,
                            telefone
                    );

                    break;

                case 5:

                    dao.listarLeitores();

                    System.out.print("ID do leitor: ");

                    dao.excluirLeitor(
                            Integer.parseInt(sc.nextLine())
                    );

                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (op != 0);
    }

    // ==========================
    // MENU EMPRÉSTIMOS
    // ==========================

    public static void menuEmprestimos() {

        int op;

        do {

            System.out.println("\n======= EMPRÉSTIMOS =======");
            System.out.println("1 - Realizar Empréstimo");
            System.out.println("2 - Devolver Livro");
            System.out.println("3 - Livros Emprestados");
            System.out.println("4 - Histórico");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {

                case 1:

                    dao.listarLivros();

                    System.out.print("ID do Livro: ");
                    int idLivro = Integer.parseInt(sc.nextLine());

                    dao.listarLeitores();

                    System.out.print("ID do Leitor: ");
                    int idLeitor = Integer.parseInt(sc.nextLine());

                    System.out.print("Dias para devolução: ");
                    int dias = Integer.parseInt(sc.nextLine());

                    dao.emprestarLivro(
                            idLivro,
                            idLeitor,
                            LocalDate.now().plusDays(dias)
                    );

                    break;

                case 2:

                    dao.historicoEmprestimos();

                    System.out.print("ID do empréstimo: ");

                    dao.devolverLivro(
                            Integer.parseInt(sc.nextLine())
                    );

                    break;

                case 3:
                    dao.livrosEmprestados();
                    break;

                case 4:
                    dao.historicoEmprestimos();
                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (op != 0);
    }
}