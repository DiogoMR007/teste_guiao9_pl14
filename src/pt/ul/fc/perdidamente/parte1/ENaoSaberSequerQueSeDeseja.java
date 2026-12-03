package pt.ul.fc.perdidamente.parte1;

/** Funções do módulo parte1. */
public class ENaoSaberSequerQueSeDeseja {

    public static void eNaoSaberSequerQueSeDeseja() {
        System.out.println("E não saber sequer que se deseja");
        eTerCaDentroUmAstroQueFlameja();
    }

    public static void eTerCaDentroUmAstroQueFlameja() {
        System.out.println("É ter cá dentro um astro que flameja");
        eTerGarrasEAsasDeCondor();
    }

    public static void eTerGarrasEAsasDeCondor() {
        System.out.println("É ter garras e asas de condor");
        // Esta espera só acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 61000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        eEAmarTeAssimPerdidamente();
        eSeresAlmaESangueEVidaEmMim();
    }

    public static void eEAmarTeAssimPerdidamente() {
        System.out.println("E é amar-te, assim, perdidamente");
    }

    public static void eSeresAlmaESangueEVidaEmMim() {
        System.out.println("É seres alma, e sangue, e vida em mim");
        // Atencao: Esta pausa foi posta aqui para simular um servidor lento.
        // Tem de ser removida antes de entregar. Senão o programa fica muito
        // lento.
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eDizeLoCantandoATodaAGente() {
        System.out.println("E dizê-lo cantando a toda a gente");
        eEAmarTeAssimPerdidamente2();
    }

    public static void eEAmarTeAssimPerdidamente2() {
        System.out.println("E é amar-te, assim, perdidamente");
        eESeresAlmaESangueEVidaEmMim();
    }

    public static void eESeresAlmaESangueEVidaEmMim() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
    }
}
