package ui;

import service.*;
import repository.*;
import model.*;
import java.util.Scanner;

public class Menu {
    private AlunoService alunoService;
    private ProfessorService professorService;
    private CursoService cursoService;
    private TurmaService turmaService;
    private Scanner sc = new Scanner(System.in);

    public Menu() {
        alunoService = new AlunoService(new AlunoRepository());
        professorService = new ProfessorService(new ProfessorRepository());
        cursoService = new CursoService(new CursoRepository());
        turmaService = new TurmaService(new TurmaRepository());
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== MENU EDUCONNECT ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Cadastrar Curso");
            System.out.println("4 - Criar Turma");
            System.out.println("5 - Associar Aluno a Turma");
            System.out.println("6 - Registrar Avaliação");
            System.out.println("7 - Relatórios");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> alunoService.cadastrarAlunoUI(sc);
                case 2 -> professorService.cadastrarProfessorUI(sc);
                case 3 -> cursoService.cadastrarCursoUI(sc);
                case 4 -> {
                    Professor p = professorService.selecionarProfessorUI(sc);
                    Curso c = cursoService.selecionarCursoUI(sc);
                    turmaService.criarTurmaUI(sc, p, c);
                }
                case 5 -> {
                    Turma t = turmaService.selecionarTurmaUI(sc);
                    Aluno a = alunoService.selecionarAlunoUI(sc);
                    t.adicionarAluno(a);
                    System.out.println("Aluno associado à turma com sucesso!");
                }
                case 6 -> {
                    Turma t = turmaService.selecionarTurmaUI(sc);
                    Aluno a = alunoService.selecionarAlunoUI(sc);
                    turmaService.registrarAvaliacaoUI(sc, t, a);
                }
                case 7 -> turmaService.gerarRelatoriosUI();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
