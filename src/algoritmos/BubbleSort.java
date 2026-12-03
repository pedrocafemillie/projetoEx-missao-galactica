package algoritmos;

import java.util.ArrayList;
import modelo.Estatisticas;
import modelo.Tripulante;

public class BubbleSort {

    // Compara os vizinhos e vai levando o maior código para o fim da lista.
    public static void ordenar(ArrayList<Tripulante> lista,
            Estatisticas stats, boolean passoAPasso) {
        int n = lista.size();

        for (int i = 0; i < n - 1; i++) {
            boolean houveTroca = false;

            if (passoAPasso) {
                System.out.println("\n★ Bubble Sort · passagem " + (i + 1));
            }

            // Os últimos i itens já estão no lugar, então não preciso comparar eles de novo.
            for (int j = 0; j < n - i - 1; j++) {
                Tripulante atual = lista.get(j);
                Tripulante proximo = lista.get(j + 1);
                stats.comparacoes++;

                if (atual.getCodigo() > proximo.getCodigo()) {
                    if (passoAPasso) {
                        System.out.println(atual.getNome() + " (" + atual.getCodigo() + ") > "
                            + proximo.getNome() + " (" + proximo.getCodigo() + ")? SIM -> trocam de assento.");
                    }

                    lista.set(j, proximo);
                    lista.set(j + 1, atual);
                    stats.trocas++;
                    houveTroca = true;
                } else if (passoAPasso) {
                    System.out.println(atual.getNome() + " (" + atual.getCodigo() + ") > "
                        + proximo.getNome() + " (" + proximo.getCodigo() + ")? NÃO -> "
                        + atual.getNome() + " fica onde está.");
                }
            }

            if (passoAPasso) {
                System.out.println("Fim da passagem " + (i + 1)
                    + " | Comparações: " + stats.comparacoes
                    + " | Trocas: " + stats.trocas);
            }

            // Se ninguém trocou de lugar, a lista já está em ordem e posso parar.
            if (!houveTroca) {
                break;
            }
        }
    }
}
