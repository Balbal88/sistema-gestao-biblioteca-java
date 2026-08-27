import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {

        for (Livro l : livros) {

            if (l.getId() == livro.getId()) {
                System.out.println("Já existe um livro com esse ID.");
                return;
            }
        }

        livros.add(livro);

        System.out.println("Livro cadastrado com sucesso!");
    }

    public void cadastrarUsuario(Usuario usuario)
            throws UsuarioCadastradoException {

        for (Usuario u : usuarios) {

            if (u.getId() == usuario.getId()) {

                throw new UsuarioCadastradoException(
                        "Já existe um usuário com esse ID."
                );
            }
        }

        usuarios.add(usuario);

        System.out.println("Usuário cadastrado com sucesso!");
    }

    public Livro procurarLivro(int id)
            throws LivroNaoEncontradoException {

        for (Livro livro : livros) {

            if (livro.getId() == id) {
                return livro;
            }
        }

        throw new LivroNaoEncontradoException(
                "Livro não encontrado."
        );
    }

    public Usuario procurarUsuario(int id)
            throws UsuarioNaoEncontradoException {

        for (Usuario usuario : usuarios) {

            if (usuario.getId() == id) {
                return usuario;
            }
        }

        throw new UsuarioNaoEncontradoException(
                "Usuário não encontrado."
        );
    }

    public void listarLivros() {

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        System.out.println("\n--- LIVROS ---");

        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public void listarUsuarios() {

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\n--- USUÁRIOS ---");

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    public void realizarEmprestimo(int idLivro, int idUsuario)
            throws LivroNaoEncontradoException,
            UsuarioNaoEncontradoException,
            LivroIndisponivelException {

        Livro livro = procurarLivro(idLivro);
        Usuario usuario = procurarUsuario(idUsuario);

        if (!livro.isDisponivel()) {

            throw new LivroIndisponivelException(
                    "Esse livro já está emprestado."
            );
        }

        Emprestimo emprestimo =
                new Emprestimo(livro, usuario);

        emprestimos.add(emprestimo);

        livro.setDisponivel(false);

        System.out.println("Empréstimo realizado com sucesso!");
    }

    public void devolverLivro(int idLivro, int idUsuario)
            throws LivroNaoEncontradoException,
            UsuarioNaoEncontradoException,
            EmprestimoNaoEncontradoException {

        Livro livro = procurarLivro(idLivro);
        Usuario usuario = procurarUsuario(idUsuario);

        Emprestimo emprestimoEncontrado = null;

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.getLivro().getId() == livro.getId()
                    && emprestimo.getUsuario().getId() == usuario.getId()) {

                emprestimoEncontrado = emprestimo;
                break;
            }
        }

        if (emprestimoEncontrado == null) {

            throw new EmprestimoNaoEncontradoException(
                    "Esse usuário não possui esse livro emprestado."
            );
        }

        emprestimos.remove(emprestimoEncontrado);

        livro.setDisponivel(true);

        System.out.println("Livro devolvido com sucesso!");
    }

    public void listarEmprestimos() {

        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo.");
            return;
        }

        System.out.println("\n--- EMPRÉSTIMOS ---");

        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }
}
