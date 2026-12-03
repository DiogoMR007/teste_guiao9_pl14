package pt.ul.fc.bemcapaz.parte1;

/** Funções do módulo parte1. */
public class NoMeioDisto {

    public static void noMeioDisto() {
        System.out.println("No meio disto");
        haSempreADuvida();
    }

    public static void haSempreADuvida() {
        // Já não há pausas nesta função...
        System.out.println("Há sempre a dúvida");
    }

    public static void velhosAmigos() {
        System.out.println("Velhos amigos");
        porAi();
        // Já em modo rápido.
        noMeioDisto2(true);
        haSempreADuvida2();
        velhosAmigos2();
        porAi2();
    }

    public static void porAi() {
        System.out.println("Por aí");
    }

    public static void noMeioDisto2() {
        // Atenção: A versao sem argumentos usa o modo lento, usado so durante o
        // desenvolvimento. Para correr a serio, chamar com rapido = true...
        noMeioDisto2(false);
    }

    public static void noMeioDisto2(boolean rapido) {
        System.out.println("No meio disto");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 78000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void haSempreADuvida2() {
        System.out.println("Há sempre a dúvida");
    }

    public static void velhosAmigos2() {
        System.out.println("Velhos amigos");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 21000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void porAi2() {
        System.out.println("Por aí");
    }
}
