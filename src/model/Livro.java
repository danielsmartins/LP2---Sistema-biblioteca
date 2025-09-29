package model;

public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private int quantidade;

    public Livro(String titulo, String autor, int ano, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.quantidade = quantidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void emprestar() {
        if (quantidade <= 0) {
            throw new IllegalStateException("Livro indisponível!");
        }
        quantidade--;
    }

    public void devolver() {
        quantidade++;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + ano + ") | Estoque: " + quantidade;
    }
}
