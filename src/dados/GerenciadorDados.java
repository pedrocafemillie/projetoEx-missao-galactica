package dados;

import modelo.Tripulante;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Random;

// Cuida do cadastro salvo: carregar, guardar e criar a tripulação inicial.
public class GerenciadorDados {
    private static final String ARQUIVO = "tripulantes.txt";
    private static final Random RAND = new Random();
    private static final String[] NOMES = {
        "Andrey Robótico", "Pedro Estelar", "Luiz Espacial", "Arthur Alienígena",
        "Thomas Estrelas", "Marcelo Lunar", "Gastão Cometa", "Bianca Marciana",
        "Virginia Nebulosa", "Renan Galáctico", "Weslley Zodíaco", "Matheus Meteorito",
        "Heitor Laser", "Murilo Binário", "Gabriela Telepática", "Maria Galáxias",
        "João Sorridente", "Sarah Cósmica", "Henrique Disco", "Pablo Saturno",
        "Rodrigo Plutão", "Fabiana Nebulosa", "Michele Gravidade", "Yasmin Negro",
        "Israel Cósmico", "Eduardo Turbina", "Adriana Asteroide", "Victor Pulsar",
        "Priscila Jato", "Valquíria Marte"
    };
    private static final String[] PLANETAS = {
        "Marte", "Júpiter", "Plutão", "Vênus", "Mercúrio", "Vega", "Netuno",
        "Saturno", "Kepler", "Órion", "Urano", "Sírius", "Andrômeda", "Terra"
    };
    private static final String[] FUNCOES = {
        "Piloto", "Engenheiro de dobra", "Navegador", "Cozinheiro espacial",
        "Astrônomo", "Técnico de antenas", "Comandante", "Médico de bordo",
        "Mecânico", "Cartógrafo", "Cientista", "Comunicações", "Observador",
        "Botânico", "Músico de bordo"
    };

    public static void carregar(ArrayList<Tripulante> tripulantes) {
        if (!Files.exists(Paths.get(ARQUIVO))) {
            criarBaseInicial(tripulantes);
            salvar(tripulantes);
            return;
        }

        try (BufferedReader leitor = Files.newBufferedReader(Paths.get(ARQUIVO), StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                String[] campos = linha.split(";", -1);
                if (campos.length != 4) {
                    System.out.println("Uma linha fora do formato foi ignorada.");
                    continue;
                }
                try {
                    int codigo = Integer.parseInt(campos[0].trim());
                    String nome = campos[1].trim();
                    String planeta = campos[2].trim();
                    String funcao = campos[3].trim();
                    if (codigo < 10_000_000 || codigo > 99_999_999 || nome.isEmpty()
                            || planeta.isEmpty() || funcao.isEmpty() || codigoExiste(tripulantes, codigo)) {
                        System.out.println("Um registro inválido ou repetido foi ignorado.");
                        continue;
                    }
                    tripulantes.add(new Tripulante(codigo, nome, planeta, funcao));
                } catch (NumberFormatException e) {
                    System.out.println("Um código inválido foi ignorado.");
                }
            }
        } catch (IOException e) {
            System.out.println("Não consegui ler o arquivo: " + e.getMessage());
        }

        // Se o arquivo estava vazio ou só tinha linhas ruins, volto para a base inicial.
        if (tripulantes.isEmpty()) {
            criarBaseInicial(tripulantes);
            salvar(tripulantes);
        }
    }

    public static void salvar(ArrayList<Tripulante> tripulantes) {
        try (BufferedWriter escritor = Files.newBufferedWriter(Paths.get(ARQUIVO), StandardCharsets.UTF_8)) {
            for (Tripulante t : tripulantes) {
                if (t.getNome().contains(";") || t.getPlaneta().contains(";")
                        || t.getFuncao().contains(";")) continue;
                escritor.write(t.gerarLinha());
                escritor.newLine();
            }
        } catch (IOException e) {
            System.out.println("Não consegui salvar o arquivo: " + e.getMessage());
        }
    }

    public static int gerarCodigoUnico(ArrayList<Tripulante> tripulantes) {
        int codigo;
        do {
            codigo = 10_000_000 + RAND.nextInt(90_000_000);
        } while (codigoExiste(tripulantes, codigo));
        return codigo;
    }

    public static boolean codigoExiste(ArrayList<Tripulante> tripulantes, int codigo) {
        for (Tripulante t : tripulantes) {
            if (t.getCodigo() == codigo) return true;
        }
        return false;
    }

    private static void criarBaseInicial(ArrayList<Tripulante> lista) {
        lista.add(new Tripulante(50318842, "Zibo Zumbido", "Marte", "Piloto"));
        lista.add(new Tripulante(21004571, "Quark Quarkinho", "Marte", "Engenheiro de dobra"));
        lista.add(new Tripulante(38820019, "Lumi Lunar", "Júpiter", "Navegadora"));
        lista.add(new Tripulante(12093355, "Gloop Gelatina", "Plutão", "Cozinheiro espacial"));
        lista.add(new Tripulante(77410028, "Cometa Clotilde", "Vênus", "Astrônoma"));
        lista.add(new Tripulante(45001276, "Pixel Pulsar", "Mercúrio", "Técnica de antenas"));
        lista.add(new Tripulante(63390114, "Vovó Vortex", "Vega", "Comandante"));
        lista.add(new Tripulante(29981530, "Plim Plutônico", "Plutão", "Médico de bordo"));
        lista.add(new Tripulante(84120967, "Fafá Foguete", "Vênus", "Mecânica"));
        lista.add(new Tripulante(16672043, "Nebulosa Nina", "Netuno", "Cartógrafa"));
        lista.add(new Tripulante(57033218, "Orbi Orbital", "Saturno", "Piloto reserva"));
        lista.add(new Tripulante(33450981, "Tico Telescópio", "Marte", "Observador"));
        lista.add(new Tripulante(90215574, "Jujuba Jupiteriana", "Júpiter", "Botânica"));
        lista.add(new Tripulante(41127730, "Kiko Kepler", "Kepler", "Cientista"));
        lista.add(new Tripulante(72208815, "Zuzu Zigue-Zague", "Órion", "Acrobata gravitacional"));
        lista.add(new Tripulante(25560349, "Mimi Meteoro", "Urano", "Comunicações"));
        lista.add(new Tripulante(68873002, "Astro Astrolábio", "Sírius", "Navegador"));
        lista.add(new Tripulante(19940278, "Bolota Buraco-Negro", "Andrômeda", "Guardião da despensa"));
        lista.add(new Tripulante(54417763, "Tchuca Titânica", "Saturno", "Faxineira estelar"));
        lista.add(new Tripulante(80031496, "Gugu Galáxia", "Vega", "Músico de bordo"));

        // Os nomes inventados completam os 50 tripulantes iniciais.
        for (int i = 0; i < NOMES.length; i++) {
            lista.add(new Tripulante(gerarCodigoUnico(lista), NOMES[i],
                    PLANETAS[i % PLANETAS.length], FUNCOES[i % FUNCOES.length]));
        }
    }
}
