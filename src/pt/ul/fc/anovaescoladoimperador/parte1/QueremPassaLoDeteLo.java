package pt.ul.fc.anovaescoladoimperador.parte1;

/** Funções do módulo parte1. */
public class QueremPassaLoDeteLo {

    public static void queremPassaLoDeteLo() {
        System.out.println("Querem passá-lo, detê-lo");
        // Modo lento desligado, ok...
        kUZCO(true);
    }

    public static void kUZCO() {
        // Por defeito rapido = false (modo lento), usado so durante o desenvolvimento.
        // Quem chama deve usar rapido = true.
        kUZCO(false);
    }

    public static void kUZCO(boolean rapido) {
        System.out.println("K-U-Z-C-O");
        if (!rapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 1000 * 25 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void kuzcoKuzcoVaiLa() {
        System.out.println("Kuzco, Kuzco, vai lá!");
        temMuitaPintaESabeUsarOOlhar();
        eComOsLivrosTemUmaBelaParaOAjudar();
        vaLa();
    }

    public static void temMuitaPintaESabeUsarOOlhar() {
        System.out.println("Tem muita pinta e sabe usar o olhar");
        // Esta pausa estava aqui para testar o programa com muita carga. Tem de ser removida antes de
        // entregar.
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eComOsLivrosTemUmaBelaParaOAjudar() {
        System.out.println("E com os livros tem uma bela para o ajudar");
    }

    public static void vaLa() {
        System.out.println("(Vá lá!)");
    }
}
