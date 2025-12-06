package service;

import model.Aluno;
import repository.AlunoRepository;
import java.util.Scanner;

public class AlunoService {
    private AlunoRepository repo;

    public AlunoService(AlunoRepository repo) {
        this.repo = repo;
    }

    public void cadastrarAluno(String nome, String login, String senha, String matricula, String curso) {
        Aluno aluno = new Aluno(nome, login, senha, matricula, curso);
        repo.salvar(aluno);
    }

    public void cadastrarAlunoUI(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Login: ");
        String login = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();
        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();
        System.out.print("Curso: ");
        String curso = sc.nextLine();

        cadastrarAluno(nome, login, senha, matricula, curso);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void listarAlunos() {
        for (Aluno a : repo.listarTodos()) {
            System.out.println(a.gerarRelatorio());
        }
    }

    public Aluno selecionarAlunoUI(Scanner sc) {
        listarAlunos();
        System.out.print("Digite a matrícula do aluno: ");
        String matricula = sc.nextLine();
        return repo.buscarPorMatricula(matricula);
    }
}
