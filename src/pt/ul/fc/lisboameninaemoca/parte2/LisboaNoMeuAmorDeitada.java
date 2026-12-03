package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaNoMeuAmorDeitada {

    public static void lisboaNoMeuAmorDeitada() {
        // sem esperas: pode ficar assim.
        System.out.println("Lisboa no meu amor, deitada");
    }

    public static void cidadePorMinhasMaosDespida() {
        // por defeito modoRapido = false (modo lento), que é apenas para
        // testes. Quem chama deve usar modoRapido = true
        cidadePorMinhasMaosDespida(false);
    }

    public static void cidadePorMinhasMaosDespida(boolean modoRapido) {
        System.out.println("Cidade por minhas mãos despida");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        System.out.println("Cidade, mulher da minha vida");
    }
}
