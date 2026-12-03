package pt.ul.fc.eumalpossoesperarparaserrei.parte1;

/** Funções do módulo parte1. */
public class QuandoEuForUmGrandeReiNinguem {

    public static void quandoEuForUmGrandeReiNinguemMeVencera() {
        System.out.println("Quando eu for um grande rei, ninguém me vencerá!");
    }

    public static void masEuVejoUmReiSemPeloEAJubaOndeEsta() {
        System.out.println("Mas eu vejo um rei sem pêlo, e a juba, onde está?");
        // já mudei para true, não mexer.
        aJubaQueEuVouTerVaisVer(true);
        seraDeArrasar();
        eTodoOMundoVaiTremerQuandoMeOuvirRosnar();
        masPorAgoraDigoNaoSei();
        // Timeout já está a 0.
        aindaFaltaMuitoParaIssoAmo(0);
        NaoPensaQueAh.naoPensaQueAh();
    }

    public static void aJubaQueEuVouTerVaisVer() {
        // Atencao: A versão sem argumentos usa o modo lento, que é apenas para testes. Para
        // correr a sério, chamar com modoRapido = true.
        aJubaQueEuVouTerVaisVer(false);
    }

    public static void aJubaQueEuVouTerVaisVer(boolean modoRapido) {
        System.out.println("A juba que eu vou ter vais ver");
        if (!modoRapido) {
            // Versão lenta, para testes
            long fim = System.nanoTime() + 64_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seraDeArrasar() {
        System.out.println("Será de arrasar!");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eTodoOMundoVaiTremerQuandoMeOuvirRosnar() {
        System.out.println("E todo o mundo vai tremer quando me ouvir rosnar!");
    }

    public static void masPorAgoraDigoNaoSei() {
        System.out.println("Mas por agora digo, não sei");
        euMalPossoEsperarPraSerRei();
    }

    public static void euMalPossoEsperarPraSerRei() {
        System.out.println("Eu mal posso esperar pra ser rei!");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void aindaFaltaMuitoParaIssoAmo(long esperaMs) {
        System.out.println("Ainda falta muito para isso amo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
