package service;

import model.*;
import java.util.*;

public class BibliotecaService {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Livro> livros = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarUsuario(Usuario u) {
        usuarios.add(u);
    }

    public void cadastrarLivro(Livro l) {
        livros.add(l);
    }

    public Emprestimo realizarEmprestimo(String matricula, String titulo) {
        Usuario u = usuarios.stream()
                .filter(us -> us.getMatricula().equals(matricula))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Livro l = livros.stream()
                .filter(li -> li.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        l.emprestar();
        Emprestimo e = new Emprestimo(u, l);
        emprestimos.add(e);
        return e;
    }

    public void devolver(int idEmprestimo) {
        Emprestimo e = emprestimos.stream()
                .filter(emp -> emp.getId() == idEmprestimo)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Empréstimo não encontrado"));
        e.devolver();
    }

    public void listarEmprestimosEmAndamento() {
        emprestimos.stream()
                .filter(Emprestimo::emAndamento)
                .forEach(System.out::println);
    }
}

