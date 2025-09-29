package model;

import java.time.LocalDate;

public class Emprestimo {
    private static int contador = 1;
    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.id = contador++;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = dataEmprestimo.plusDays(usuario.getPrazoDias());
        this.dataDevolucao = null;
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void devolver() {
        this.dataDevolucao = LocalDate.now();
        livro.devolver();
    }

    public boolean emAndamento() {
        return dataDevolucao == null;
    }

    @Override
    public String toString() {
        return "Empréstimo #" + id +
                " | Usuário: " + usuario +
                " | Livro: " + livro.getTitulo() +
                " | Data: " + dataEmprestimo +
                " | Previsto: " + dataPrevista +
                (dataDevolucao == null ? " | Em andamento" : " | Devolvido em " + dataDevolucao);
    }
}
