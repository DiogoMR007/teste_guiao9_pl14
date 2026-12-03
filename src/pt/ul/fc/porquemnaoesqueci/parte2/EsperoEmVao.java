package pt.ul.fc.porquemnaoesqueci.parte2;

/** Funções do módulo parte2. */
public class EsperoEmVao {

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void esperoEmVao(long atrasoMs) {
        System.out.println("Espero em vão.");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void porTemposAntigos(long atrasoMs) {
        System.out.println("Por tempos antigos,");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void porUmaCancao() {
        System.out.println("Por uma canção.");
    }

    public static void aindaProcuro() {
        System.out.println("Ainda procuro,");
    }

    public static void porQuemNaoEsqueci() {
        // tODO: rever se este passo é mesmo necessário...
        System.out.println("Por quem não esqueci.");
    }

    public static void porQuemJaNaoVolta() {
        System.out.println("Por quem já não volta,");
        // código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 67 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        porQuemEuPerdi();
    }

    public static void porQuemEuPerdi() {
        System.out.println("Por quem eu perdi.");
    }
}
