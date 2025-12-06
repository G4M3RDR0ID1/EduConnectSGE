package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {
    private List<Curso> cursos = new ArrayList<>();

    public void salvar(Curso curso) {
        cursos.add(curso);
    }

    public List<Curso> listarTodos() {
        return cursos;
    }

    public Curso buscarPorCodigo(String codigo) {
        return cursos.stream()
                     .filter(c -> c.getCodigo().equals(codigo))
                     .findFirst()
                     .orElse(null);
    }
}
