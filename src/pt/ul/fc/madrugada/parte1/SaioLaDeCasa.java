package pt.ul.fc.madrugada.parte1;

import pt.ul.fc.madrugada.parte2.JuntoAsMinhasCartas;
import pt.ul.fc.madrugada.parte2.VouSimplificarFicoSempreQue2;

/** Funções do módulo parte1. */
public class SaioLaDeCasa {

    public static void saioLaDeCasa() {
        System.out.println("Saio lá de casa");
    }

    public static void aEstradaEstavaMolhada() {
        System.out.println("A estrada estava molhada");
        quantosNaoQueriam();
        verMeEscorregar();
        saidaBalancada();
        JuntoAsMinhasCartas.entaoSeNaoPercebS();
        JuntoAsMinhasCartas.vouSimplificarFicoSempreQuePedes();
        VouSimplificarFicoSempreQue2.entaoSeNaoPercebes();
        // aqui ja nao e a versao de depuracao.
        VouSimplificarFicoSempreQue2.masIssoVaiMudarSeTuQuiseres2(true);
    }

    public static void quantosNaoQueriam() {
        System.out.println("Quantos não queriam");
    }

    public static void verMeEscorregar() {
        System.out.println("Ver-me escorregar");
    }

    public static void saidaBalancada() {
        System.out.println("Saída balançada");
        caioDeMadrugada();
    }

    public static void caioDeMadrugada() {
        System.out.println("Caio de madrugada");
        aEsperaTantoTempo();
        // atencao: isto chama a versao lenta (de depuracao).
        EntaoSeNaoPercebes.queAcabeiDeViver();
        JuntoAsMinhasCartas.juntoAsMinhasCartas();
        // esta espera só foi posta para testes. Tem de ficar a 0 antes de publicar!
        JuntoAsMinhasCartas.pensandoBemNasAspas(5_000);
    }

    public static void aEsperaTantoTempo() {
        System.out.println("À espera tanto tempo");
        // pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ficoPresoNoTeuOlhar();
        EntaoSeNaoPercebes.entaoSeNaoPercebes();
        EntaoSeNaoPercebes.vouSimplificarFicoSempreQuePedes();
    }

    public static void ficoPresoNoTeuOlhar() {
        // removi o atraso de teste que estava aqui.
        System.out.println("Fico preso no teu olhar");
    }
}
