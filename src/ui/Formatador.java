package ui;

import modelo.Tripulante;

// Deixa as listas e as tabelas do console mais fáceis de ler.
public class Formatador {
    private Formatador() { }

    public static String completar(String texto, int largura) {
        StringBuilder textoFormatado = new StringBuilder(texto);
        while (textoFormatado.length() < largura) textoFormatado.append(' ');
        return textoFormatado.toString();
    }

    public static void listarTripulantes(Tripulante[] vetor, int tamanho) {
        System.out.println();
        System.out.println(completar("Nº", 5) + completar("Código", 12)
                + completar("Nome", 26) + completar("Planeta", 16) + "Função");
        System.out.println("-------------------------------------------------------------------------");
        for (int i = 0; i < tamanho; i++) {
            Tripulante t = vetor[i];
            System.out.println(completar(String.valueOf(i + 1), 5)
                    + completar(String.valueOf(t.getCodigo()), 12)
                    + completar(t.getNome(), 26) + completar(t.getPlaneta(), 16) + t.getFuncao());
        }
        System.out.println("Total: " + tamanho + " tripulantes");
    }

    public static void listarTripulantes(java.util.ArrayList<Tripulante> lista) {
        listarTripulantes(lista.toArray(new Tripulante[0]), lista.size());
    }
}
