package dados;

import algoritmos.QuickSort;
import modelo.Estatisticas;
import modelo.Tripulante;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

// Gera dados de teste sem misturar a corrida com o cadastro salvo no arquivo.
public class GeradorTripulantes {
    private static final Random RAND = new Random();
    private static final String[] NOMES = {
        "Zibo Zumbido", "Quark Quarkinho", "Lumi Lunar", "Gloop Gelatina",
        "Pixel Pulsar", "Plim Plutônico", "Fafá Foguete", "Orbi Orbital",
        "Tico Telescópio", "Kiko Kepler", "Zuzu Zigue-Zague", "Mimi Meteoro",
        "Gugu Galáxia", "Pipoca Cósmica", "Xuxu Nebulosa", "Pingo Estelar"
    };
    private static final String[] PLANETAS = {
        "Marte", "Júpiter", "Plutão", "Vênus", "Mercúrio", "Vega", "Netuno",
        "Saturno", "Urano", "Órion", "Sírius", "Andrômeda", "Kepler"
    };
    private static final String[] FUNCOES = {
        "Piloto", "Navegador", "Cozinheiro", "Mecânico", "Cientista", "Médico",
        "Astrônomo", "Comunicações", "Botânico", "Faxineiro estelar"
    };

    public static ArrayList<Tripulante> montarMassaTeste(ArrayList<Tripulante> cadastro, int qtd) {
        ArrayList<Tripulante> massa = new ArrayList<>();
        if (qtd == 50 && cadastro.size() >= 50) {
            massa.addAll(cadastro.subList(0, 50));
        } else {
            Set<Integer> codigos = new HashSet<>();
            while (massa.size() < qtd) {
                int codigo = 10_000_000 + RAND.nextInt(90_000_000);
                if (codigos.add(codigo)) {
                    int i = massa.size();
                    massa.add(new Tripulante(codigo,
                            NOMES[RAND.nextInt(NOMES.length)] + " " + (i + 1),
                            PLANETAS[RAND.nextInt(PLANETAS.length)],
                            FUNCOES[RAND.nextInt(FUNCOES.length)]));
                }
            }
        }

        // A corrida parte de uma base crescente; depois cada situação recebe sua cópia.
        QuickSort.ordenar(massa, new Estatisticas(), false);
        return massa;
    }
}
