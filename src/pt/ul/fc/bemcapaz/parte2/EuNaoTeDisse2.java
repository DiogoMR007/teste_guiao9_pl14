package pt.ul.fc.bemcapaz.parte2;

/** Funções do módulo parte2. */
public class EuNaoTeDisse2 {

    public static void euNaoTeDisse() {
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Nunca fui bem capaz");
        tuNaoMeOuviste();
    }

    public static void tuNaoMeOuviste() {
        System.out.println("Tu não me ouviste");
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
        euNaoTeDisse2();
    }

    public static void euNaoTeDisse2() {
        System.out.println("Eu não te disse");
        nuncaFuiBemCapaz2();
        tuNaoMeOuviste2();
        TodosSabemosQue.aPacienciaTemLimites();
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste2() {
        System.out.println("Tu não me ouviste");
        naoVouVoltarAtras2();
        // Este timeout só foi posto para testes. É para pôr a 0 antes de entregar.
        TodosSabemosQue.todosSabemosQue(10_000);
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
    }
}
