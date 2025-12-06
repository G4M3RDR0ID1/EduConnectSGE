package model;

public class CursoPresencial extends Curso {
    private String sala;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        if (sala == null || sala.isBlank()) throw new IllegalArgumentException("Sala inválida");
        this.sala = sala;
    }

    public String getSala() { return sala; }

    @Override
    public String toString() {
        return "CursoPresencial{nome='" + getNome() + "', codigo='" + getCodigo() +
               "', cargaHoraria=" + getCargaHoraria() + ", sala='" + sala + "'}";
    }
}
