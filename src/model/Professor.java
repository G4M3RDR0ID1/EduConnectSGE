package model;

public class Professor extends Usuario implements Relatorio {
    private String especialidade;
    private String registro;

    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    public String getEspecialidade() { return especialidade; }
    public String getRegistro() { return registro; }

    @Override
    public String gerarRelatorio() {
        return "Relatório Professor: " + getNome() + " | Registro: " + registro + " | Especialidade: " + especialidade;
    }

    @Override
    public String toString() {
        return gerarRelatorio();
    }
}
