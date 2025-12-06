package model;

public class Curso implements Relatorio {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }

    @Override
    public String gerarRelatorio() {
        return "Relatório Curso: " + nome + " | Código: " + codigo + " | CH: " + cargaHoraria + "h";
    }

    @Override
    public String toString() {
        return gerarRelatorio();
    }
}
