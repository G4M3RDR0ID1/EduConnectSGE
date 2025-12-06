package model;

public class Aluno extends Usuario implements Relatorio {
    private String matricula;
    private String curso;

    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }

    @Override
    public String gerarRelatorio() {
        return "Relatório Aluno: " + getNome() + " | Matrícula: " + matricula + " | Curso: " + curso;
    }

    @Override
    public String toString() {
        return gerarRelatorio();
    }
}
