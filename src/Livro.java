public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        String situacao;

        if (disponivel) {
            situacao = "Disponível";
        } else {
            situacao = "Emprestado";
        }

        return "ID: " + id +
                " | Título: " + titulo +
                " | Autor: " + autor +
                " | Situação: " + situacao;
    }
}
