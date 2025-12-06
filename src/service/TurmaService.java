package service;

import model.*;
import repository.TurmaRepository;
import java.util.Scanner;

public class TurmaService {
    private TurmaRepository repo;

    public TurmaService(TurmaRepository repo) {
        this.repo = repo;
    }

    public void criarTurma(String codigo, Professor professor, Curso curso) {
        Turma t = new Turma(codigo, professor, curso);
        repo.salvar(t);
    }

    public void criarTurmaUI(Scanner sc, Professor professor, Curso curso) {
        System.out.print("Código da turma: ");
        String codigo = sc.nextLine();
        criarTurma(codigo, professor, curso);
        System.out.println("Turma criada com sucesso!");
    }

    public void registrarAvaliacaoUI(Scanner sc, Turma turma, Aluno aluno) {
        System.out.print("Descrição da avaliação: ");
        String desc = sc.nextLine();
        Avaliacao av = new Avaliacao(desc);
        System.out.print("Nota (0 a 10): ");
        double nota = sc.nextDouble();
        sc.nextLine();
        av.atribuirNota(nota);
        turma.registrarAvaliacao(aluno.getMatricula(), av);
        System.out.println("Avaliação registrada!");
    }

    public void gerarRelatoriosUI() {
        for (Turma t : repo.listarTodos()) {
            System.out.println(t.resumoTurma());
            for (Aluno a : t.getListaAlunos()) {
                System.out.println("Avaliações do aluno " + a.getNome() + ": " + t.obterAvaliacoes(a.getMatricula()));
            }
        }
    }

    public Turma selecionarTurmaUI(Scanner sc) {
        for (Turma t : repo.listarTodos()) {
            System.out.println(t.resumoTurma());
        }
        System.out.print("Digite o código da turma: ");
        String codigo = sc.nextLine();
        return repo.buscarPorCodigo(codigo);
    }
}
