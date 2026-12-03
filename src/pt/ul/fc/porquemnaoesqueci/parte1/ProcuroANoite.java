package pt.ul.fc.porquemnaoesqueci.parte1;

/** Funções do módulo parte1. */
public class ProcuroANoite {

    public static void procuroANoite() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Procuro à noite,");
        // Modo lento desligado, ok.
        umSinalDeTi(true);
        esperoANoite();
        porQuemNaoEsqueci();
        euPecoANoite();
    }

    public static void umSinalDeTi() {
        // Sem argumentos, corre em modo lento, que só serve para
        // depuração. Quem chama deve usar rapido = true.
        umSinalDeTi(false);
    }

    public static void umSinalDeTi(boolean rapido) {
        System.out.println("Um sinal de ti.");
        if (!rapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 49 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void esperoANoite() {
        System.out.println("Espero à noite,");
        // esta espera ativa serve para simular uma carga muito grande. Deve ser
        // retirada antes de publicar o codigo. Sem isso, o programa fica super
        // lento...
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void porQuemNaoEsqueci() {
        System.out.println("Por quem não esqueci.");
    }

    public static void euPecoANoite() {
        System.out.println("Eu peço à noite,");
    }

    public static void umSinalDeTi2() {
        System.out.println("Um sinal de ti.");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void quemEuNaoEsqueci() {
        System.out.println("Quem eu não esqueci...");
    }

    public static void porSinaisPerdidos() {
        System.out.println("Por sinais perdidos,");
    }
}
