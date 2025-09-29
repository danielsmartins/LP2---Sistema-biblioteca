

import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {
        BibliotecaService service = new BibliotecaService();

        // Cadastro de usuários
        service.cadastrarUsuario(new Aluno("A001", "Daniel", "Engenharia"));
        service.cadastrarUsuario(new Professor("P001", "Gabriela", "Computação"));

        // Cadastro de livros
        service.cadastrarLivro(new Livro("Java Básico", "Deitel", 2010, 3));
        service.cadastrarLivro(new Livro("Estruturas de Dados", "Cormen", 2009, 1));

        // Empréstimos
        System.out.println(">> Realizando empréstimos...");
        service.realizarEmprestimo("A001", "Java Básico");
        service.realizarEmprestimo("P001", "Estruturas de Dados");

        // Listar empréstimos em andamento
        System.out.println("\n>> Empréstimos em andamento:");
        service.listarEmprestimosEmAndamento();

        // Devolução
        System.out.println("\n>> Devolvendo empréstimo #1");
        service.devolver(1);

        System.out.println("\n>> Empréstimos em andamento:");
        service.listarEmprestimosEmAndamento();
    }
}