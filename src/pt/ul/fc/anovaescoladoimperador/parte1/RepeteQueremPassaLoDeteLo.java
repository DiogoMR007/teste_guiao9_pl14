package pt.ul.fc.anovaescoladoimperador.parte1;

/** Funções do módulo parte1. */
public class RepeteQueremPassaLoDeteLo {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void queremPassaLoDeteLo(long pausaMs) {
        System.out.println("Querem passá-lo, detê-lo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void kUZCO() {
        System.out.println("K-U-Z-C-O");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void kuzcoKuzcoVaiLa(long pausaMs) {
        System.out.println("Kuzco, Kuzco, vai lá!");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void temMuitaPintaESabeUsarOOlhar() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("Tem muita pinta e sabe usar o olhar");
    }

    public static void eComOsLivrosTemUmaBelaParaOAjudar() {
        System.out.println("E com os livros tem uma bela para o ajudar");
        // código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 62000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void vaLa() {
        // Sem argumentos, corre em modo lento, que so serve para depuracao. Em
        // producao e preciso passar true.
        vaLa(false);
    }

    public static void vaLa(boolean rapido) {
        System.out.println("(Vá lá!)");
        if (!rapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 20 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
