import dados.GerenciadorDados;
import modelo.Tripulante;
import relatorios.GrandeCorrida;
import ui.Telas;

import java.util.ArrayList;

// Esse é o ponto de entrada: carrega a lista e encaminha as opções do menu.
public class Main {
    public static void main(String[] args) {
        ArrayList<Tripulante> tripulantes = new ArrayList<>();
        GerenciadorDados.carregar(tripulantes);
        System.out.println("Tripulantes na estação: " + tripulantes.size());

        int op;
        do {
            Telas.mostrarMenu();
            op = Telas.lerInt("Escolha uma opção: ");

            switch (op) {
                case 1: Telas.registrarTripulante(tripulantes); break;
                case 2: Telas.listarTripulantes(tripulantes); break;
                case 3: Telas.organizarEmbarque(tripulantes); break;
                case 4: Telas.modoPassoAPasso(tripulantes); break;
                case 5: GrandeCorrida.executar(tripulantes); break;
                case 0:
                    GerenciadorDados.salvar(tripulantes);
                    System.out.println("Missão encerrada.");
                    break;
                default: System.out.println("Opção inválida.");
            }
        } while (op != 0);
    }
}
