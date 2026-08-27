import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n==========================");
            System.out.println("    SISTEMA DE BIBLIOTECA");
            System.out.println("==========================");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Cadastrar usuário");
            System.out.println("3 - Listar livros");
            System.out.println("4 - Listar usuários");
            System.out.println("5 - Fazer empréstimo");
            System.out.println("6 - Devolver livro");
            System.out.println("7 - Listar empréstimos");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");

            try {

                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:

                        System.out.print("ID do livro: ");
                        int idLivro = Integer.parseInt(scanner.nextLine());

                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();

                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();

                        Livro livro = new Livro(
                                idLivro,
                                titulo,
                                autor
                        );

                        biblioteca.cadastrarLivro(livro);

                        break;

                    case 2:

                        System.out.print("ID do usuário: ");
                        int idUsuario = Integer.parseInt(scanner.nextLine());

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        Usuario usuario = new Usuario(
                                idUsuario,
                                nome
                        );

                        biblioteca.cadastrarUsuario(usuario);

                        break;

                    case 3:

                        biblioteca.listarLivros();

                        break;

                    case 4:

                        biblioteca.listarUsuarios();

                        break;

                    case 5:

                        System.out.print("ID do livro: ");
                        int livroEmprestimo =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("ID do usuário: ");
                        int usuarioEmprestimo =
                                Integer.parseInt(scanner.nextLine());

                        biblioteca.realizarEmprestimo(
                                livroEmprestimo,
                                usuarioEmprestimo
                        );

                        break;

                    case 6:

                        System.out.print("ID do livro: ");
                        int livroDevolucao =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("ID do usuário: ");
                        int usuarioDevolucao =
                                Integer.parseInt(scanner.nextLine());

                        biblioteca.devolverLivro(
                                livroDevolucao,
                                usuarioDevolucao
                        );

                        break;

                    case 7:

                        biblioteca.listarEmprestimos();

                        break;

                    case 0:

                        System.out.println("Programa encerrado.");

                        break;

                    default:

                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Digite apenas números quando solicitado."
                );

            } catch (LivroIndisponivelException |
                     LivroNaoEncontradoException |
                     UsuarioNaoEncontradoException |
                     UsuarioCadastradoException |
                     EmprestimoNaoEncontradoException e) {

                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
