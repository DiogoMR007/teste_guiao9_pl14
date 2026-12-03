package pt.ul.fc.bemcapaz.parte2;

/** Funções do módulo parte2. */
public class EuNaoTeDisse3 {

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)
    public static void euNaoTeDisse(long timeoutMs) {
        System.out.println("Eu não te disse");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void nuncaFuiBemCapaz() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste() {
        // isto ja foi otimizado, nao e preciso mexer.
        System.out.println("Tu não me ouviste");
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
        // pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void euNaoTeDisse2() {
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste2() {
        // Modo de depuracao ja desligado aqui...
        System.out.println("Tu não me ouviste");
        naoVouVoltarAtras2();
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
        EuNaoTeDisse4.euNaoTeDisse();
    }
}
