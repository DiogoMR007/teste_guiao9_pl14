package pt.ul.fc.seteamo.parte2;

/** Funções do módulo parte2. */
public class OohSeTeAmo {

    public static void oohSeTeAmo() {
        // Por defeito rapido = false (modo lento), que e apenas para testes. Em producao e
        // preciso passar true.
        oohSeTeAmo(false);
    }

    public static void oohSeTeAmo(boolean rapido) {
        System.out.println("Ooh, se te amo");
        if (!rapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 21 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seNaoTenho() {
        // Isto já foi otimizado, não é preciso mexer...
        System.out.println("Se não tenho");
    }

    public static void oohAVergonha() {
        System.out.println("Ooh, a vergonha");
    }

    public static void deDizer() {
        System.out.println("De dizer");
    }

    public static void euNao() {
        System.out.println("Eu não");
    }

    public static void euNao2() {
        System.out.println("Eu não");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 66000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
