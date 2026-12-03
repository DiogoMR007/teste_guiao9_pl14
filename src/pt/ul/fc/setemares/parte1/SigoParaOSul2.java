package pt.ul.fc.setemares.parte1;

/** Funções do módulo parte1. */
public class SigoParaOSul2 {

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
    }

    public static void seteMares() {
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
    }

    public static void sigoParaOSul2() {
        System.out.println("Sigo para o sul");
    }

    public static void seteMares2() {
        // antes havia aqui um timeout; ja foi removido.
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
