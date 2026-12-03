package pt.ul.fc.valenunca.parte1;

import pt.ul.fc.valenunca.parte2.MaisValeNuncaMaisCrescer;

/** Funções do módulo parte1. */
public class NuncaMaisBeber {

    public static void nuncaMaisBeber() {
        System.out.println("Nunca mais beber");
    }

    public static void maisValeNuncaMaisCrescer() {
        System.out.println("Mais vale nunca mais crescer");
        agoraEADoer();
    }

    public static void agoraEADoer() {
        System.out.println("Agora é a doer");
        // NOTA: Este atraso serve apenas para imitar um calculo demorado. Nao esquecer de o tirar antes de
        // publicar. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void maisValeNunca() {
        System.out.println("Mais vale nunca");
        nuncaApetecer();
    }

    public static void nuncaApetecer() {
        System.out.println("Nunca apetecer");
    }

    public static void maisValeNada() {
        System.out.println("Mais vale nada");
    }

    public static void nuncaEscolher() {
        System.out.println("Nunca escolher");
        MaisValeNuncaMaisCrescer.maisValeNuncaMaisCrescer();
        MaisValeNuncaMaisCrescer.vaisOuvirEVer();
    }
}
