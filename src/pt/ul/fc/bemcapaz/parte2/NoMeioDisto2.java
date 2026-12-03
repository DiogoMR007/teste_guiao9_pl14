package pt.ul.fc.bemcapaz.parte2;

/** Funções do módulo parte2. */
public class NoMeioDisto2 {

    public static void noMeioDisto() {
        System.out.println("No meio disto");
    }

    public static void haSempreADuvida() {
        System.out.println("Há sempre a dúvida");
        velhosAmigos();
        EuNaoTeDisse3.euNaoTeDisse2();
        EuNaoTeDisse3.nuncaFuiBemCapaz2();
        EuNaoTeDisse3.tuNaoMeOuviste2();
    }

    public static void velhosAmigos() {
        System.out.println("Velhos amigos");
        porAi();
        noMeioDisto2();
        EuNaoTeDisse3.nuncaFuiBemCapaz();
        EuNaoTeDisse3.tuNaoMeOuviste();
        EuNaoTeDisse3.naoVouVoltarAtras();
    }

    public static void porAi() {
        System.out.println("Por aí");
    }

    public static void noMeioDisto2() {
        System.out.println("No meio disto");
        haSempreADuvida2();
    }

    public static void haSempreADuvida2() {
        System.out.println("Há sempre a dúvida");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        velhosAmigos2();
        porAi2();
    }

    public static void velhosAmigos2() {
        System.out.println("Velhos amigos");
    }

    public static void porAi2() {
        System.out.println("Por aí");
        // espera desligada (0 ms)...
        EuNaoTeDisse3.euNaoTeDisse(0);
    }
}
