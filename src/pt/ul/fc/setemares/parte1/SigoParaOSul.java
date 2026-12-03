package pt.ul.fc.setemares.parte1;

/** Funções do módulo parte1. */
public class SigoParaOSul {

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void foramTantasAsTormentas(long esperaMs) {
        System.out.println("Foram tantas as tormentas");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void queTivemosDeEnfrentar() {
        System.out.println("Que tivemos de enfrentar");
        chegareiAmorNaVoltaDaMare();
        aiTroqueiTePorUmMarAoSul();
        hojeNumVentoDoNorte();
        // Espera desligada (0 ms).
        fogoDeOutraSorte(0);
        SigoParaOSul2.sigoParaOSul();
    }

    public static void chegareiAmorNaVoltaDaMare() {
        System.out.println("Chegarei, amor, na volta da maré");
    }

    public static void aiTroqueiTePorUmMarAoSul() {
        System.out.println("Ai, troquei-te por um mar ao sul");
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void fogoDeOutraSorte(long esperaMs) {
        System.out.println("Fogo de outra sorte");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
