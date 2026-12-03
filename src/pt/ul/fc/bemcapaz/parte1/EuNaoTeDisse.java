package pt.ul.fc.bemcapaz.parte1;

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
    }

    public static void naoVouVoltarAtras() {
        System.out.println("Não vou voltar atrás");
    }

    public static void euNaoTeDisse2() {
        System.out.println("Eu não te disse");
        nuncaFuiBemCapaz2();
        SabiaEuQueAndavas.dissoDoQueEu();
        SabiaEuQueAndavas.seEuUmDia();
        SabiaEuQueAndavas.procureiEstarSozinho();
    }

    public static void nuncaFuiBemCapaz2() {
        System.out.println("Nunca fui bem capaz");
        tuNaoMeOuviste2();
        naoVouVoltarAtras2();
        // Esta chamada ainda está em modo lento. Se ninguém mudar isto, o
        // programa fica muito lento
        SabiaEuQueAndavas.sabiaEuQueAndavas();
        SabiaEuQueAndavas.tristeESozinho();
        SabiaEuQueAndavas.masAVidaTemMais();
    }

    public static void tuNaoMeOuviste2() {
        System.out.println("Tu não me ouviste");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void naoVouVoltarAtras2() {
        System.out.println("Não vou voltar atrás");
    }
}
