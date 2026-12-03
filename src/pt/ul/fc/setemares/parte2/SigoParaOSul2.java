package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class SigoParaOSul2 {

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
    }

    public static void seteMares() {
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Em producao e preciso passar
        // true!
        hojeNumVentoDoNorte(false);
    }

    public static void hojeNumVentoDoNorte(boolean rapido) {
        System.out.println("Hoje, num vento do norte");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 37_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
        sigoParaOSul2();
    }

    public static void sigoParaOSul2() {
        System.out.println("Sigo para o sul");
        seteMares2();
        hojeNumVentoDoNorte2();
        FogoDeOutraSorte.fogoDeOutraSorte();
        FogoDeOutraSorte.sigoParaOSul();
        FogoDeOutraSorte.seteMares();
        FogoDeOutraSorte.hojeNumVentoDoNorte();
        FogoDeOutraSorte.fogoDeOutraSorte2();
        FogoDeOutraSorte.sigoParaOSul2();
        FogoDeOutraSorte.seteMares2();
    }

    public static void seteMares2() {
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
    }
}
