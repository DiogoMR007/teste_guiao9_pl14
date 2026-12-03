package pt.ul.fc.setemares.parte1;

import pt.ul.fc.setemares.parte2.SigoParaOSul;

/** Funções do módulo parte1. */
public class AiCidadeABeiraMarAoSul {

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void aiCidadeABeiraMarAoSul(long pausaMs) {
        System.out.println("Ai, cidade à beira-mar ao sul");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void hojeNumVentoDoNorte() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte();
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
    }

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        seteMares();
    }

    public static void seteMares() {
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte2();
    }

    public static void fogoDeOutraSorte2() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("Fogo de outra sorte");
        SigoParaOSul.sigoParaOSul();
    }
}
