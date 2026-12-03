package pt.ul.fc.bemcapaz.parte2;

/** Funções do módulo parte2. */
public class EuNaoTeDisse3 {

    public static void euNaoTeDisse() {
        System.out.println("Eu não te disse");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 44 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void nuncaFuiBemCapaz() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste() {
        System.out.println("Tu não me ouviste");
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
    }

    public static void euNaoTeDisse2() {
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste2() {
        // TODO: rever se este passo é mesmo necessário!
        System.out.println("Tu não me ouviste");
        naoVouVoltarAtras2();
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        EuNaoTeDisse4.euNaoTeDisse();
        EuNaoTeDisse4.nuncaFuiBemCapaz();
    }
}
