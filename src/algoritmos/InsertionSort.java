package algoritmos;

import java.util.ArrayList;
import modelo.Estatisticas;
import modelo.Tripulante;

public class InsertionSort {

    // Pega cada tripulante e encaixa na posição certa entre os que já estão ordenados.
    public static void ordenar(ArrayList<Tripulante> lista,
            Estatisticas stats, boolean passoAPasso) {
        for (int i = 1; i < lista.size(); i++) {
            Tripulante chave = lista.get(i);
            int j = i - 1;

            if (passoAPasso) {
                System.out.println("\nInsertion Sort · posicionando "
                    + chave.getNome() + " (" + chave.getCodigo() + ")");
            }

            // Vou andando para a esquerda enquanto encontro códigos maiores que a chave.
            while (j >= 0) {
                stats.comparacoes++;

                if (lista.get(j).getCodigo() > chave.getCodigo()) {
                    if (passoAPasso) {
                        System.out.println(lista.get(j).getNome()
                            + " desloca um lugar para a direita.");
                    }

                    lista.set(j + 1, lista.get(j));
                    stats.trocas++; // aqui o contador representa deslocamentos, não trocas entre dois itens
                    j--;
                } else {
                    break;
                }
            }

            // O espaço que ficou livre é onde a chave deve entrar.
            lista.set(j + 1, chave);

            if (passoAPasso) {
                System.out.println(chave.getNome() + " fica na posição " + (j + 2) + ".");
            }
        }
    }
}
