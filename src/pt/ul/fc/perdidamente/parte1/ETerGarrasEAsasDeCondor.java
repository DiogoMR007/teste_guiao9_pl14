package pt.ul.fc.perdidamente.parte1;

/** Funções do módulo parte1. */
public class ETerGarrasEAsasDeCondor {

    public static void eTerGarrasEAsasDeCondor() {
        // XXX: A versao sem argumentos usa o modo lento, que e apenas para testes. Para correr a serio,
        // chamar com rapido = true.
        eTerGarrasEAsasDeCondor(false);
    }

    public static void eTerGarrasEAsasDeCondor(boolean rapido) {
        System.out.println("É ter garras e asas de condor");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 80 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void eTerFomeETerSedeDeInfinito() {
        System.out.println("É ter fome, é ter sede de infinito");
    }

    public static void porElmoAsManhasDeOiroEDeCetim() {
        // Por defeito rapido = false (modo lento), usado só durante o desenvolvimento. Antes de
        // publicar, passar rapido = true!
        porElmoAsManhasDeOiroEDeCetim(false);
    }

    public static void porElmoAsManhasDeOiroEDeCetim(boolean rapido) {
        System.out.println("Por elmo, as manhãs de oiro e de cetim");
        if (!rapido) {
            // So para depuracao: espera bastante
            long fim = System.nanoTime() + 10_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void eCondensarOMundoNumSoGrito() {
        System.out.println("É condensar o mundo num só grito");
    }

    public static void eEAmarTeAssimPerdidamente() {
        System.out.println("E é amar-te, assim, perdidamente");
        eESeresAlmaESangueEVidaEmMim();
        eDizeLoCantandoATodaAGente();
    }

    public static void eESeresAlmaESangueEVidaEmMim() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
    }

    public static void eDizeLoCantandoATodaAGente() {
        System.out.println("E dizê-lo cantando a toda a gente");
    }

    public static void eEAmarTeAssimPerdidamente2() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("E é amar-te, assim, perdidamente");
    }
}
