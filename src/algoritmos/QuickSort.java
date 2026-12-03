package algoritmos;

import java.util.ArrayList;
import modelo.Estatisticas;
import modelo.Tripulante;

public class QuickSort {

    // Escolhe o pivô, separa os menores dos maiores e repete nas duas partes.
    public static void ordenar(ArrayList<Tripulante> lista,
            Estatisticas stats, boolean passoAPasso) {
        quickSort(lista, 0, lista.size() - 1, stats, passoAPasso);
    }

    private static void quickSort(ArrayList<Tripulante> lista, int inicio, int fim,
            Estatisticas stats, boolean passoAPasso) {
        // Trecho com zero ou um elemento já está ordenado.
        if (inicio >= fim) {
            return;
        }

        int esquerda = inicio;
        int direita = fim;
        int pivo = lista.get((inicio + fim) / 2).getCodigo();

        if (passoAPasso) {
            System.out.println("\nQuick Sort · pivô: " + pivo);
        }

        while (esquerda <= direita) {
            // A esquerda avança até achar um código que deveria ficar depois do pivô.
            while (esquerda <= fim) {
                stats.comparacoes++;
                if (lista.get(esquerda).getCodigo() < pivo) {
                    esquerda++;
                } else {
                    break;
                }
            }

            // A direita recua até achar um código que deveria ficar antes do pivô.
            while (direita >= inicio) {
                stats.comparacoes++;
                if (lista.get(direita).getCodigo() > pivo) {
                    direita--;
                } else {
                    break;
                }
            }

            // Se os índices ainda não se cruzaram, troco os dois itens de lado.
            if (esquerda <= direita) {
                if (esquerda != direita) {
                    Tripulante auxiliar = lista.get(esquerda);
                    Tripulante outro = lista.get(direita);
                    lista.set(esquerda, outro);
                    lista.set(direita, auxiliar);
                    stats.trocas++;

                    if (passoAPasso) {
                        System.out.println("Troca: " + auxiliar.getNome()
                            + " com " + outro.getNome() + ".");
                    }
                }

                esquerda++;
                direita--;
            }
        }

        // O pivô já separou a lista; agora ordeno cada lado por recursão.
        if (inicio < direita) {
            quickSort(lista, inicio, direita, stats, passoAPasso);
        }
        if (esquerda < fim) {
            quickSort(lista, esquerda, fim, stats, passoAPasso);
        }
    }
}
