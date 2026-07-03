package app.menu;

import app.dao.EmprestimoDAO;
import app.dao.LivroDAO;
import app.dao.UsuarioDAO;
import app.model.Livro;
import app.model.Usuario;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);

    private final LivroDAO livroDAO = new LivroDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final EmprestimoDAO emprestimoDAO = new EmprestimoDAO();

    public void iniciar() {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> listarLivros();
                case 3 -> buscarLivro();
                case 4 -> editarLivro();
                case 5 -> excluirLivro();
                case 6 -> cadastrarUsuario();
                case 7 -> listarUsuarios();
                case 8 -> buscarUsuario();
                case 9 -> registrarEmprestimo();
                case 10 -> registrarDevolucao();
                case 11 -> listarEmprestimosAtivos();
                case 12 -> relatorios();
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n====== LIBRARY SYSTEM ======");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Listar livros");
        System.out.println("3 - Buscar livro");
        System.out.println("4 - Editar livro");
        System.out.println("5 - Excluir livro");
        System.out.println("6 - Cadastrar usuário");
        System.out.println("7 - Listar usuários");
        System.out.println("8 - Buscar usuário por CPF");
        System.out.println("9 - Registrar empréstimo");
        System.out.println("10 - Registrar devolução");
        System.out.println("11 - Listar empréstimos ativos");
        System.out.println("12 - Relatórios");
        System.out.println("0 - Sair");
    }

    private void cadastrarLivro() {
        System.out.println("\n--- Cadastro de Livro ---");

        String titulo = lerTexto("Título: ");
        String autor = lerTexto("Autor: ");
        String categoria = lerTexto("Categoria: ");
        int ano = lerInteiro("Ano de publicação: ");

        Livro livro = new Livro(titulo, autor, categoria, ano);
        livroDAO.cadastrar(livro);
    }

    private void listarLivros() {
        System.out.println("\n--- Lista de Livros ---");

        List<Livro> livros = livroDAO.listar();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            livros.forEach(System.out::println);
        }
    }

    private void buscarLivro() {
        System.out.println("\n--- Buscar Livro ---");

        String titulo = lerTexto("Digite o título: ");
        List<Livro> livros = livroDAO.buscarPorTitulo(titulo);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
        } else {
            livros.forEach(System.out::println);
        }
    }

    private void editarLivro() {
        System.out.println("\n--- Editar Livro ---");

        int id = lerInteiro("ID do livro: ");
        String titulo = lerTexto("Novo título: ");
        String autor = lerTexto("Novo autor: ");
        String categoria = lerTexto("Nova categoria: ");
        int ano = lerInteiro("Novo ano: ");
        boolean disponivel = lerBooleano("Disponível? (s/n): ");

        Livro livro = new Livro(id, titulo, autor, categoria, ano, disponivel);
        livroDAO.editar(livro);
    }

    private void excluirLivro() {
        System.out.println("\n--- Excluir Livro ---");

        int id = lerInteiro("ID do livro: ");
        livroDAO.excluir(id);
    }

    private void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de Usuário ---");

        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String email = lerTexto("Email: ");
        String telefone = lerTexto("Telefone: ");

        Usuario usuario = new Usuario(nome, cpf, email, telefone);
        usuarioDAO.cadastrar(usuario);
    }

    private void listarUsuarios() {
        System.out.println("\n--- Lista de Usuários ---");

        List<Usuario> usuarios = usuarioDAO.listar();

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            usuarios.forEach(System.out::println);
        }
    }

    private void buscarUsuario() {
        System.out.println("\n--- Buscar Usuário ---");

        String cpf = lerTexto("Digite o CPF: ");
        Usuario usuario = usuarioDAO.buscarPorCpf(cpf);

        if (usuario == null) {
            System.out.println("Usuário não encontrado.");
        } else {
            System.out.println(usuario);
        }
    }

    private void registrarEmprestimo() {
        System.out.println("\n--- Registrar Empréstimo ---");

        int livroId = lerInteiro("ID do livro: ");
        int usuarioId = lerInteiro("ID do usuário: ");

        emprestimoDAO.registrarEmprestimo(livroId, usuarioId);
    }

    private void registrarDevolucao() {
        System.out.println("\n--- Registrar Devolução ---");

        int emprestimoId = lerInteiro("ID do empréstimo: ");
        int livroId = lerInteiro("ID do livro: ");

        emprestimoDAO.registrarDevolucao(emprestimoId, livroId);
    }

    private void listarEmprestimosAtivos() {
        System.out.println("\n--- Empréstimos Ativos ---");

        var emprestimos = emprestimoDAO.listarAtivos();

        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo.");
        } else {
            emprestimos.forEach(System.out::println);
        }
    }

    private void relatorios() {
        System.out.println("\n--- Relatórios ---");
        System.out.println("Total de livros: " + livroDAO.contarLivros());
        System.out.println("Livros disponíveis: " + livroDAO.contarDisponiveis());
        System.out.println("Total de usuários: " + usuarioDAO.contarUsuarios());
        System.out.println("Empréstimos ativos: " + emprestimoDAO.contarEmprestimosAtivos());
        System.out.println("Empréstimos atrasados: " + emprestimoDAO.contarAtrasados());
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private boolean lerBooleano(String mensagem) {
        System.out.print(mensagem);
        String resposta = scanner.nextLine();
        return resposta.equalsIgnoreCase("s");
    }
}