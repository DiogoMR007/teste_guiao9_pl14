package pt.ul.fc.valenunca.parte1;

/** Funções do módulo parte1. */
public class NuncaMaisQuerer {

    public static void nuncaMaisQuerer() {
        // Nao mexer: esta funcao e rapida!
        System.out.println("Nunca mais querer");
        maisValeNuncaMaisCrescer();
    }

    public static void maisValeNuncaMaisCrescer() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Mais vale nunca mais crescer");
    }

    public static void eTeEVeCerebroEmFugaADominar() {
        System.out.println("É tê e vê cérebro em fuga a dominar");
        genePreguicosoELetal();
        olhaProQueEuFaco();
        maisValeNunca();
        MaisValeNada.maisValeNuncaMaisCrescer();
    }

    public static void genePreguicosoELetal() {
        System.out.println("Gene preguiçoso e letal");
    }

    public static void olhaProQueEuFaco() {
        System.out.println("Olha pró que eu faço");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void maisValeNunca() {
        System.out.println("Mais vale nunca");
        nuncaAprender();
    }

    public static void nuncaAprender() {
        System.out.println("Nunca aprender");
        MaisValeNada.maisValeNada();
        MaisValeNada.nuncaMaisQuerer();
    }
}
