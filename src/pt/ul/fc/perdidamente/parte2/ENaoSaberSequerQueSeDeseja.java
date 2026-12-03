package pt.ul.fc.perdidamente.parte2;

/** Funções do módulo parte2. */
public class ENaoSaberSequerQueSeDeseja {

    public static void eNaoSaberSequerQueSeDeseja() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Antes de publicar, passar
        // modoRapido = true!
        eNaoSaberSequerQueSeDeseja(false);
    }

    public static void eNaoSaberSequerQueSeDeseja(boolean modoRapido) {
        System.out.println("E não saber sequer que se deseja");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 54 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void eTerCaDentroUmAstroQueFlameja() {
        System.out.println("É ter cá dentro um astro que flameja");
    }

    public static void eTerGarrasEAsasDeCondor() {
        System.out.println("É ter garras e asas de condor");
    }

    public static void eEAmarTeAssimPerdidamente() {
        System.out.println("E é amar-te, assim, perdidamente");
    }

    public static void eSeresAlmaESangueEVidaEmMim() {
        System.out.println("É seres alma, e sangue, e vida em mim");
        // NOTA: esta pausa simula uma operação muito pesada. Não esquecer de a tirar
        // antes de publicar. Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void eDizeLoCantandoATodaAGente(long timeoutMs) {
        System.out.println("E dizê-lo cantando a toda a gente");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eEAmarTeAssimPerdidamente2() {
        System.out.println("E é amar-te, assim, perdidamente");
        eESeresAlmaESangueEVidaEmMim();
        EDizeLoCantandoATodaAGente.eDizeLoCantandoATodaAGente();
    }

    public static void eESeresAlmaESangueEVidaEmMim() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
    }
}
