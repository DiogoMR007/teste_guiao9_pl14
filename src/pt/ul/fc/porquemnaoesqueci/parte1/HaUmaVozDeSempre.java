package pt.ul.fc.porquemnaoesqueci.parte1;

import pt.ul.fc.porquemnaoesqueci.parte2.EsperoEmVao;

/** Funções do módulo parte1. */
public class HaUmaVozDeSempre {

    public static void haUmaVozDeSempre() {
        System.out.println("Há uma voz de sempre,");
    }

    public static void queChamaPorMim() {
        System.out.println("Que chama por mim.");
        paraQueEuLembre();
        EsperoEmVao.porQuemJaNaoVolta();
    }

    public static void paraQueEuLembre() {
        System.out.println("Para que eu lembre,");
        queANoiteTemFim();
        aindaProcuro();
        ProcuroANoite.porSinaisPerdidos();
        // Espera desligada (0 ms)!
        EsperoEmVao.esperoEmVao(0);
        // Atenção: este valor de espera serve apenas para testar. Tem de ficar a 0 antes de
        // publicar!
        EsperoEmVao.porTemposAntigos(1000 * 10);
        EsperoEmVao.porUmaCancao();
        EsperoEmVao.aindaProcuro();
        EsperoEmVao.porQuemNaoEsqueci();
    }

    public static void queANoiteTemFim() {
        System.out.println("Que a noite tem fim.");
    }

    public static void aindaProcuro() {
        System.out.println("Ainda procuro,");
        porQuemNaoEsqueci();
        emNomeDeUmSonho();
        ProcuroANoite.umSinalDeTi2();
        ProcuroANoite.quemEuNaoEsqueci();
    }

    public static void porQuemNaoEsqueci() {
        // Já não há pausas nesta função...
        System.out.println("Por quem não esqueci.");
    }

    public static void emNomeDeUmSonho() {
        System.out.println("Em nome de um sonho,");
        emNomeDeTi();
        ProcuroANoite.procuroANoite();
    }

    public static void emNomeDeTi() {
        System.out.println("Em nome de ti.");
    }
}
