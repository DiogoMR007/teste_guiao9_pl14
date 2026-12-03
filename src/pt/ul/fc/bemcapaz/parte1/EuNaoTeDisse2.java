package pt.ul.fc.bemcapaz.parte1;

/** Funções do módulo parte1. */
public class EuNaoTeDisse2 {

    public static void euNaoTeDisse() {
        System.out.println("Eu não te disse");
        // Ja em modo rapido!
        nuncaFuiBemCapaz(true);
        tuNaoMeOuviste();
    }

    public static void nuncaFuiBemCapaz() {
        // A versao sem argumentos usa o modo lento, pensado so para depurar.
        // Quem chama deve usar rapido = true.
        nuncaFuiBemCapaz(false);
    }

    public static void nuncaFuiBemCapaz(boolean rapido) {
        System.out.println("Nunca fui bem capaz");
        if (!rapido) {
            // versao lenta, para testes.
            long fim = System.nanoTime() + 1000 * 37 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void tuNaoMeOuviste() {
        System.out.println("Tu não me ouviste");
        naoVouVoltarAtras();
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
        euNaoTeDisse2();
    }

    public static void euNaoTeDisse2() {
        // ja nao ha pausas nesta funcao.
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste2() {
        System.out.println("Tu não me ouviste");
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
        TodosSabemosQue.todosSabemosQue();
        TodosSabemosQue.aPacienciaTemLimites();
        TodosSabemosQue.eNoFundoJaDei();
        TodosSabemosQue.bemLaNoFundoPecoTe();
    }
}
