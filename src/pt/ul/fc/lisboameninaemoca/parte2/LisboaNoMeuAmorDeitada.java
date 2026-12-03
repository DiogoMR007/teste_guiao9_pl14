package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaNoMeuAmorDeitada {

    public static void lisboaNoMeuAmorDeitada() {
        // a versão sem argumentos usa o modo lento, usado só durante o
        // desenvolvimento. Quem chama deve usar modoRapido = true.
        lisboaNoMeuAmorDeitada(false);
    }

    public static void lisboaNoMeuAmorDeitada(boolean modoRapido) {
        System.out.println("Lisboa no meu amor, deitada");
        if (!modoRapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        cidadePorMinhasMaosDespida();
        lisboaMeninaEMocaAmada();
    }

    public static void cidadePorMinhasMaosDespida() {
        System.out.println("Cidade por minhas mãos despida");
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        System.out.println("Cidade, mulher da minha vida");
    }
}
