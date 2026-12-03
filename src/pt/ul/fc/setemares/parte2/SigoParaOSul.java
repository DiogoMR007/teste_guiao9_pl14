package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class SigoParaOSul {

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
        // Espera desligada (0 ms).
        foramTantasAsTormentas(0);
        queTivemosDeEnfrentar();
        chegareiAmorNaVoltaDaMare();
        aiTroqueiTePorUmMarAoSul();
        hojeNumVentoDoNorte();
        // Ja mudei para true, nao mexer.
        SigoParaOSul2.hojeNumVentoDoNorte(true);
        SigoParaOSul2.fogoDeOutraSorte();
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void foramTantasAsTormentas(long pausaMs) {
        System.out.println("Foram tantas as tormentas");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void queTivemosDeEnfrentar() {
        System.out.println("Que tivemos de enfrentar");
    }

    public static void chegareiAmorNaVoltaDaMare() {
        System.out.println("Chegarei, amor, na volta da maré");
        // Atencao: este ciclo de espera serve apenas para imitar um cálculo demorado. Tem de
        // ser removido antes de entregar. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aiTroqueiTePorUmMarAoSul() {
        System.out.println("Ai, troquei-te por um mar ao sul");
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte();
        SigoParaOSul2.seteMares();
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
        SigoParaOSul2.sigoParaOSul();
    }
}
