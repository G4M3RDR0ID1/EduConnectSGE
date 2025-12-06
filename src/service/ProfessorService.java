package service;

import model.Professor;
import repository.ProfessorRepository;
import java.util.Scanner;

public class ProfessorService {
    private ProfessorRepository repo;

    public ProfessorService(ProfessorRepository repo) {
        this.repo = repo;
    }

    public void cadastrarProfessor(String nome, String login, String senha, String especialidade, String registro) {
        Professor p = new Professor(nome, login, senha, especialidade, registro);
        repo.salvar(p);
    }

    public void cadastrarProfessorUI(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Login: ");
        String login = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();
        System.out.print("Especialidade: ");
        String esp = sc.nextLine();
        System.out.print("Registro: ");
        String reg = sc.nextLine();

        cadastrarProfessor(nome, login, senha, esp, reg);
        System.out.println("Professor cadastrado com sucesso!");
    }

    public void listarProfessores() {
        for (Professor p : repo.listarTodos()) {
            System.out.println(p.gerarRelatorio());
        }
    }

    public Professor selecionarProfessorUI(Scanner sc) {
        listarProfessores();
        System.out.print("Digite o registro do professor: ");
        String reg = sc.nextLine();
        return repo.buscarPorRegistro(reg);
    }
}
