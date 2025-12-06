package model;

import java.util.*;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;
    private Map<String, List<Avaliacao>> avaliacoesPorMatricula; // matrícula -> avaliações

    public Turma(String codigo, Professor professor, Curso curso) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código inválido");
        if (professor == null) throw new IllegalArgumentException("Professor obrigatório");
        if (curso == null) throw new IllegalArgumentException("Curso obrigatório");
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
        this.avaliacoesPorMatricula = new HashMap<>();
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return Collections.unmodifiableList(listaAlunos); }

    public void adicionarAluno(Aluno aluno) {
        listaAlunos.add(aluno);
        avaliacoesPorMatricula.putIfAbsent(aluno.getMatricula(), new ArrayList<>());
    }

    public boolean removerAlunoPorMatricula(String matricula) {
        boolean removed = listaAlunos.removeIf(a -> a.getMatricula().equals(matricula));
        if (removed) avaliacoesPorMatricula.remove(matricula);
        return removed;
    }

    public String resumoTurma() {
        return "Turma " + codigo +
               " | Professor: " + professor.getNome() +
               " | Curso: " + curso.getNome() +
               " | Alunos matriculados: " + listaAlunos.size();
    }

    // Métodos da Fase 3
    public void registrarAvaliacao(String matricula, Avaliacao avaliacao) {
        List<Avaliacao> lista = avaliacoesPorMatricula.get(matricula);
        if (lista == null) throw new IllegalArgumentException("Aluno não matriculado na turma");
        lista.add(avaliacao);
    }

    public List<Avaliacao> obterAvaliacoes(String matricula) {
        return Collections.unmodifiableList(avaliacoesPorMatricula.getOrDefault(matricula, List.of()));
    }

    @Override
    public String toString() {
        return resumoTurma();
    }
}
