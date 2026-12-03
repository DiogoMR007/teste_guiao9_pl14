package pt.ul.fc.bemcapaz.parte1;

import pt.ul.fc.bemcapaz.parte2.EuNaoTeDisse3;
import pt.ul.fc.bemcapaz.parte2.EuNaoTeDisse4;

/** Funções do módulo parte1. */
public class TodosSabemosQue {

    public static void todosSabemosQue() {
        System.out.println("Todos sabemos que");
    }

    public static void aPacienciaTemLimites() {
        System.out.println("A paciência tem limites");
    }

    public static void eNoFundoJaDei() {
        System.out.println("E no fundo já dei");
        tudoOQueDeu();
    }

    public static void tudoOQueDeu() {
        System.out.println("Tudo o que deu");
    }

    public static void bemLaNoFundoPecoTe() {
        System.out.println("Bem lá no fundo peço-te");
        queNaoTeIrrites();
        NoMeioDisto2.noMeioDisto();
        EuNaoTeDisse3.nuncaFuiBemCapaz2();
        EuNaoTeDisse3.tuNaoMeOuviste2();
        EuNaoTeDisse4.tuNaoMeOuviste();
        EuNaoTeDisse4.naoVouVoltarAtras();
        EuNaoTeDisse4.euNaoTeDisse2();
    }

    public static void queNaoTeIrrites() {
        // Isto ja foi otimizado, nao e preciso mexer!
        System.out.println("Que não te irrites");
        aVidaHaDeTeSorrir();
    }

    public static void aVidaHaDeTeSorrir() {
        System.out.println("A vida há de te sorrir");
        // Esta espera ativa simula uma operação muito pesada. Não esquecer de a
        // tirar antes de publicar. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        comoEu();
    }

    public static void comoEu() {
        System.out.println("Como eu");
    }
}
