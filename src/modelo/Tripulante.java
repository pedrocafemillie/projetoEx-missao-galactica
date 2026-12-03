package modelo;

public class Tripulante {
    private final int codigo;
    private final String nome;
    private final String planeta;
    private final String funcao;

    public Tripulante(int codigo, String nome, String planeta, String funcao) {
        this.codigo = codigo;
        this.nome = nome;
        this.planeta = planeta;
        this.funcao = funcao;
    }
    //getters
    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    public String getFuncao() {
        return funcao;
    }
    // aqui ele formata os dados do tripulante para salvar no arquivo txt
    public String gerarLinha() {
        return codigo + ";" + nome + ";" + planeta + ";" + funcao;
    }


}
