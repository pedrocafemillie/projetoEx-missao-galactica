package relatorios;

import algoritmos.BubbleSort;
import algoritmos.InsertionSort;
import algoritmos.QuickSort;
import dados.GeradorTripulantes;
import modelo.Estatisticas;
import modelo.ResultadoOrdenacao;
import modelo.Tripulante;
import ui.Telas;

import java.util.ArrayList;
import java.util.Collections;

// A corrida prepara os cenários, mede os algoritmos e monta as tabelas.
public class GrandeCorrida {
    private static final int[] TAMANHOS = {50, 1000, 10000};
    private static final String[] SITUACOES = {"Aleatório", "Já ordenado", "Ordem inversa"};
    private static final String[] ALGORITMOS = {"Bubble Sort", "Insertion Sort", "Quick Sort"};

    private GrandeCorrida() { }

    public static void executar(ArrayList<Tripulante> cadastro) {
        ResultadoOrdenacao[][][] resultados = new ResultadoOrdenacao[3][3][3];
        System.out.println("\nA Grande Corrida vai começar!");

        for (int t = 0; t < TAMANHOS.length; t++) {
            int qtd = TAMANHOS[t];
            ArrayList<Tripulante> base = GeradorTripulantes.montarMassaTeste(cadastro, qtd);

            for (int sit = 0; sit < SITUACOES.length; sit++) {
                ArrayList<Tripulante> dados = new ArrayList<>(base);
                if (sit == 0) Collections.shuffle(dados);
                if (sit == 2) Collections.reverse(dados);
                System.out.println("\n--- n = " + qtd + " | " + SITUACOES[sit] + " ---");

                for (int alg = 0; alg < 3; alg++) {
                    ArrayList<Tripulante> copia = new ArrayList<>(dados);
                    Estatisticas stats = new Estatisticas();
                    long inicio = System.nanoTime();
                    Telas.executarOrdenacao(copia, alg + 1, stats, false);
                    double tempo = (System.nanoTime() - inicio) / 1_000_000.0;
                    resultados[alg][sit][t] = new ResultadoOrdenacao(stats, tempo);
                    System.out.printf("%-16s | %.4f ms | Comparações: %d | Trocas/deslocamentos: %d%n",
                            ALGORITMOS[alg], tempo, stats.comparacoes, stats.trocas);
                }
            }
        }
        imprimirTabelas(resultados);
        System.out.println("\nGrande Corrida finalizada.");
    }

    private static void imprimirTabelas(ResultadoOrdenacao[][][] dados) {
        System.out.println("\nTABELA DE TEMPOS (ms)");
        cabecalho();
        for (int a = 0; a < 3; a++) for (int s = 0; s < 3; s++)
            System.out.printf("%-16s %-16s %12.4f %12.4f %12.4f%n", ALGORITMOS[a], SITUACOES[s],
                    dados[a][s][0].tempoMs, dados[a][s][1].tempoMs, dados[a][s][2].tempoMs);

        System.out.println("\nTABELA DE COMPARAÇÕES");
        cabecalho();
        for (int a = 0; a < 3; a++) for (int s = 0; s < 3; s++)
            System.out.printf("%-16s %-16s %12d %12d %12d%n", ALGORITMOS[a], SITUACOES[s],
                    dados[a][s][0].estatisticas.comparacoes,
                    dados[a][s][1].estatisticas.comparacoes,
                    dados[a][s][2].estatisticas.comparacoes);

        System.out.println("\nTABELA DE TROCAS E DESLOCAMENTOS");
        cabecalho();
        for (int a = 0; a < 3; a++) for (int s = 0; s < 3; s++)
            System.out.printf("%-16s %-16s %12d %12d %12d%n", ALGORITMOS[a], SITUACOES[s],
                    dados[a][s][0].estatisticas.trocas,
                    dados[a][s][1].estatisticas.trocas,
                    dados[a][s][2].estatisticas.trocas);
    }

    private static void cabecalho() {
        System.out.printf("%-16s %-16s %12s %12s %12s%n",
                "ALGORITMO", "SITUAÇÃO", "N=50", "N=1000", "N=10000");
    }
}
