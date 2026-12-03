package modelo;

// Guarda o resultado de uma execução para mostrar depois nas tabelas.
public class ResultadoOrdenacao {
    public final Estatisticas estatisticas;
    public final double tempoMs;

    public ResultadoOrdenacao(Estatisticas estatisticas, double tempoMs) {
        this.estatisticas = estatisticas;
        this.tempoMs = tempoMs;
    }
}
