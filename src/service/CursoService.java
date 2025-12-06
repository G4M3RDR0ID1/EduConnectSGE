package service;

import model.Curso;
import repository.CursoRepository;
import java.util.Scanner;

public class CursoService {
    private CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    public void cadastrarCurso(String nome, String codigo, int cargaHoraria) {
        Curso c = new Curso(nome, codigo, cargaHoraria);
        repo.salvar(c);
    }

    public void cadastrarCursoUI(Scanner sc) {
        System.out.print("Nome do curso: ");
        String nome = sc.nextLine();
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Carga horária: ");
        int ch = sc.nextInt();
        sc.nextLine();

        cadastrarCurso(nome, codigo, ch);
        System.out.println("Curso cadastrado com sucesso!");
    }

    public void listarCursos() {
        for (Curso c : repo.listarTodos()) {
            System.out.println(c.gerarRelatorio());
        }
    }

    public Curso selecionarCursoUI(Scanner sc) {
        listarCursos();
        System.out.print("Digite o código do curso: ");
        String codigo = sc.nextLine();
        return repo.buscarPorCodigo(codigo);
    }
}
