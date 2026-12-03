package pt.ul.fc.bemcapaz.parte1;

import pt.ul.fc.bemcapaz.parte2.EuNaoTeDisse3;

/** Funções do módulo parte1. */
public class NoMeioDisto2 {

    public static void noMeioDisto() {
        System.out.println("No meio disto");
        haSempreADuvida();
    }

    public static void haSempreADuvida() {
        System.out.println("Há sempre a dúvida");
        // Pausa curta, não faz mal.
        velhosAmigos(3);
        porAi2();
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void velhosAmigos(long timeoutMs) {
        System.out.println("Velhos amigos");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        porAi();
        noMeioDisto2();
        haSempreADuvida2();
        // timeout ja esta a 0.
        velhosAmigos2(0);
    }

    public static void porAi() {
        System.out.println("Por aí");
    }

    public static void noMeioDisto2() {
        System.out.println("No meio disto");
    }

    public static void haSempreADuvida2() {
        System.out.println("Há sempre a dúvida");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void velhosAmigos2(long timeoutMs) {
        System.out.println("Velhos amigos");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void porAi2() {
        System.out.println("Por aí");
        EuNaoTeDisse3.euNaoTeDisse();
        EuNaoTeDisse3.nuncaFuiBemCapaz();
        EuNaoTeDisse3.tuNaoMeOuviste();
        EuNaoTeDisse3.naoVouVoltarAtras();
        EuNaoTeDisse3.euNaoTeDisse2();
    }
}
