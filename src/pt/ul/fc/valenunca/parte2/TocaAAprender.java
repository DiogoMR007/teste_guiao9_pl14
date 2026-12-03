package pt.ul.fc.valenunca.parte2;

/** Funções do módulo parte2. */
public class TocaAAprender {

    public static void tocaAAprender() {
        // XXX: Por omissao usa-se o modo lento, que e apenas para testes. Quem
        // chama deve usar semEspera = true!
        tocaAAprender(false);
    }

    public static void tocaAAprender(boolean semEspera) {
        System.out.println("Toca a aprender");
        if (!semEspera) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        maisValeNunca();
        // Aqui ja nao e a versao de depuracao.
        nuncaMaisSaber(true);
        maisValeNada();
        nuncaMaisBeber();
    }

    public static void maisValeNunca() {
        System.out.println("Mais vale nunca");
    }

    public static void nuncaMaisSaber() {
        // Sem argumentos, corre em modo lento, usado so durante o desenvolvimento. Quem chama
        // deve usar semEspera = true.
        nuncaMaisSaber(false);
    }

    public static void nuncaMaisSaber(boolean semEspera) {
        System.out.println("Nunca mais saber");
        if (!semEspera) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 68000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void maisValeNada() {
        System.out.println("Mais vale nada");
    }

    public static void nuncaMaisBeber() {
        System.out.println("Nunca mais beber");
    }

    public static void maisValeNuncaMaisCrescer() {
        System.out.println("Mais vale nunca mais crescer");
    }
}
