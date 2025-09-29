package model;

public abstract class Usuario {
    private String matricula;
    private String nome;
    private String curso;

    public Usuario(String matricula, String nome, String curso) {
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public abstract int getPrazoDias();

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}
