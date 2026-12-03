package pt.ul.fc.bemcapaz.parte1;

import pt.ul.fc.bemcapaz.parte2.EuNaoTeDisse2;

/** Funções do módulo parte1. */
public class EuNaoTeDisse {

    public static void euNaoTeDisse() {
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz() {
        System.out.println("Nunca fui bem capaz");
    }

    public static void tuNaoMeOuviste() {
        System.out.println("Tu não me ouviste");
        naoVouVoltarAtras();
        euNaoTeDisse2();
        nuncaFuiBemCapaz2();
        SabiaEuQueAndavas.forteQueEu();
        NoMeioDisto.haSempreADuvida();
        EuNaoTeDisse2.nuncaFuiBemCapaz();
        EuNaoTeDisse2.naoVouVoltarAtras();
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
    }

    public static void euNaoTeDisse2() {
        System.out.println("Eu não te disse");
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
        tuNaoMeOuviste2();
        naoVouVoltarAtras2();
        // Atenção: Ainda nao mudei esta chamada para modoRapido = true. Nao
        // esquecer de mudar antes de correr!
        SabiaEuQueAndavas.dissoDoQueEu();
    }

    public static void tuNaoMeOuviste2() {
        System.out.println("Tu não me ouviste");
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
        SabiaEuQueAndavas.sabiaEuQueAndavas();
    }
}
