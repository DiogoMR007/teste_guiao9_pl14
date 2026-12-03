package pt.ul.fc.valenunca.parte2;

/** Funções do módulo parte2. */
public class MaisValeNuncaMaisCrescer {

    public static void maisValeNuncaMaisCrescer() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("Mais vale nunca mais crescer");
    }

    public static void vaisOuvirEVer() {
        System.out.println("Vais ouvir e ver");
        maisValeNunca();
    }

    public static void maisValeNunca() {
        System.out.println("Mais vale nunca");
    }

    public static void nuncaMaisSaber() {
        System.out.println("Nunca mais saber");
        maisValeNada();
    }

    public static void maisValeNada() {
        System.out.println("Mais vale nada");
        // Atraso mínimo, não é problema.
        nuncaMaisQuerer(1);
        maisValeNuncaMaisCrescer2();
    }

    // esperaMs em ms; 0 desliga a espera
    public static void nuncaMaisQuerer(long esperaMs) {
        System.out.println("Nunca mais querer");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void maisValeNuncaMaisCrescer2() {
        System.out.println("Mais vale nunca mais crescer");
        // Só espera em modo de depuração (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 20 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // NOTA: isto ainda usa o modo lento, que era só para testes. Assim demora
        // uma eternidade...
        TocaAAprender.tocaAAprender();
    }
}
