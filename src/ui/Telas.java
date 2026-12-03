package ui;

import algoritmos.BubbleSort;
import algoritmos.InsertionSort;
import algoritmos.QuickSort;
import dados.GerenciadorDados;
import modelo.Estatisticas;
import modelo.Tripulante;

import java.util.ArrayList;
import java.util.Scanner;

// Aqui ficam as perguntas e mensagens do programa; Main só encaminha as opções.
public class Telas {
    private static final Scanner SC = new Scanner(System.in);
    private static final String[] ALGORITMOS = {"Bubble Sort", "Insertion Sort", "Quick Sort"};

    private Telas() { }

    public static void mostrarMenu() {
        System.out.println("\n----------------------");
        System.out.println("--- MISSÃO GALÁCTICA ---");
        System.out.println("1 - Registrar tripulante");
        System.out.println("2 - Listar tripulantes");
        System.out.println("3 - Organizar embarque");
        System.out.println("4 - Modo passo a passo");
        System.out.println("5 - A Grande Corrida");
        System.out.println("0 - Encerrar missão");
    }

    // Se entrar uma letra, peço o número de novo em vez de sair da opção.
    public static int lerInt(String mensagem) {
        System.out.print(mensagem);
        while (!SC.hasNextInt()) {
            SC.nextLine();
            System.out.print("Digite um número: ");
        }
        int valor = SC.nextInt();
        SC.nextLine();
        return valor;
    }

    public static void registrarTripulante(ArrayList<Tripulante> lista) {
        System.out.println("\n--- NOVO REGISTRO ---");
        System.out.print("Nome: ");
        String nome = SC.nextLine().trim();
        System.out.print("Planeta natal: ");
        String planeta = SC.nextLine().trim();
        System.out.print("Função a bordo: ");
        String funcao = SC.nextLine().trim();

        if (nome.isEmpty() || planeta.isEmpty() || funcao.isEmpty()) {
            System.out.println("Preencha todos os campos.");
            return;
        }
        if (nome.contains(";") || planeta.contains(";") || funcao.contains(";")) {
            System.out.println("Não use ponto e vírgula nos campos.");
            return;
        }

        int codigo = GerenciadorDados.gerarCodigoUnico(lista);
        lista.add(new Tripulante(codigo, nome, planeta, funcao));
        GerenciadorDados.salvar(lista);
        System.out.println(nome + " foi cadastrado(a)! Código galáctico: " + codigo);
    }

    public static void listarTripulantes(ArrayList<Tripulante> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum tripulante registrado.");
            return;
        }
        Formatador.listarTripulantes(lista);
    }

    public static void organizarEmbarque(ArrayList<Tripulante> tripulantes) {
        if (tripulantes.isEmpty()) {
            System.out.println("Nenhum tripulante registrado.");
            return;
        }

        System.out.println("1 - Bubble Sort\n2 - Insertion Sort\n3 - Quick Sort\n4 - Comparar os três");
        int escolha = lerInt("Escolha: ");
        if (escolha < 1 || escolha > 4) {
            System.out.println("Opção inválida.");
            return;
        }

        for (int alg = 1; alg <= 3; alg++) {
            if (escolha != 4 && escolha != alg) continue;
            ArrayList<Tripulante> copia = new ArrayList<>(tripulantes);
            Estatisticas stats = new Estatisticas();
            long inicio = System.nanoTime();
            executarOrdenacao(copia, alg, stats, false);
            double tempoMs = (System.nanoTime() - inicio) / 1_000_000.0;

            System.out.println("\n--- " + ALGORITMOS[alg - 1] + " ---");
            System.out.println("Comparações: " + stats.comparacoes);
            System.out.println("Trocas/deslocamentos: " + stats.trocas);
            System.out.printf("Tempo: %.4f ms%n", tempoMs);
            Formatador.listarTripulantes(copia);
        }
    }

    public static void modoPassoAPasso(ArrayList<Tripulante> tripulantes) {
        if (tripulantes.isEmpty()) {
            System.out.println("Nenhum tripulante registrado.");
            return;
        }
        int qtd = lerInt("Quantos tripulantes? (1 a 10): ");
        if (qtd < 1 || qtd > 10 || qtd > tripulantes.size()) {
            System.out.println("Quantidade inválida.");
            return;
        }
        int alg = lerInt("1 - Bubble, 2 - Insertion, 3 - Quick: ");
        if (alg < 1 || alg > 3) {
            System.out.println("Opção inválida.");
            return;
        }

        ArrayList<Tripulante> amostra = new ArrayList<>(tripulantes.subList(0, qtd));
        Estatisticas stats = new Estatisticas();
        executarOrdenacao(amostra, alg, stats, true);
        System.out.println("\nFila final:");
        Formatador.listarTripulantes(amostra);
        System.out.println("Comparações: " + stats.comparacoes + " | Trocas/deslocamentos: " + stats.trocas);
    }

    // A escolha acontece aqui, mas cada algoritmo continua no seu próprio arquivo.
    public static void executarOrdenacao(ArrayList<Tripulante> lista, int alg,
            Estatisticas stats, boolean passoAPasso) {
        if (alg == 1) BubbleSort.ordenar(lista, stats, passoAPasso);
        else if (alg == 2) InsertionSort.ordenar(lista, stats, passoAPasso);
        else if (alg == 3) QuickSort.ordenar(lista, stats, passoAPasso);
    }
}
