package pt.ul.fc.bemcapaz.parte1;

import pt.ul.fc.bemcapaz.parte2.EuNaoTeDisse2;

/** Funções do módulo parte1. */
public class NoMeioDisto {

    public static void noMeioDisto() {
        // Já não há pausas nesta função.
        System.out.println("No meio disto");
    }

    public static void haSempreADuvida() {
        System.out.println("Há sempre a dúvida");
        // modoRapido = true: sem esperas.
        velhosAmigos(true);
        EuNaoTeDisse2.euNaoTeDisse();
    }

    public static void velhosAmigos() {
        // Sem argumentos, corre em modo lento, pensado só para depurar. Quem
        // chama deve usar modoRapido = true.
        velhosAmigos(false);
    }

    public static void velhosAmigos(boolean modoRapido) {
        System.out.println("Velhos amigos");
        if (!modoRapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 52 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Atraso de teste ja retirado (0)
        porAi(0);
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void porAi(long timeoutMs) {
        System.out.println("Por aí");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        noMeioDisto2();
    }

    public static void noMeioDisto2() {
        System.out.println("No meio disto");
        // modoRapido = true: sem esperas
        haSempreADuvida2(true);
        velhosAmigos2();
        porAi2();
    }

    public static void haSempreADuvida2() {
        // por defeito modoRapido = false (modo lento), que é apenas para
        // testes. Quem chama deve usar modoRapido = true.
        haSempreADuvida2(false);
    }

    public static void haSempreADuvida2(boolean modoRapido) {
        System.out.println("Há sempre a dúvida");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 36 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void velhosAmigos2() {
        System.out.println("Velhos amigos");
    }

    public static void porAi2() {
        System.out.println("Por aí");
    }
}
