package pt.ul.fc.perdidamente.parte2;

/** Funções do módulo parte2. */
public class ETerGarrasEAsasDeCondor {

    public static void eTerGarrasEAsasDeCondor() {
        System.out.println("É ter garras e asas de condor");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eTerFomeETerSedeDeInfinito() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Quem chama deve usar
        // modoRapido = true.
        eTerFomeETerSedeDeInfinito(false);
    }

    public static void eTerFomeETerSedeDeInfinito(boolean modoRapido) {
        System.out.println("É ter fome, é ter sede de infinito");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void porElmoAsManhasDeOiroEDeCetim() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Por elmo, as manhãs de oiro e de cetim");
    }

    public static void eCondensarOMundoNumSoGrito() {
        System.out.println("É condensar o mundo num só grito");
        eEAmarTeAssimPerdidamente();
        eESeresAlmaESangueEVidaEmMim();
    }

    public static void eEAmarTeAssimPerdidamente() {
        System.out.println("E é amar-te, assim, perdidamente");
    }

    public static void eESeresAlmaESangueEVidaEmMim() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
        eDizeLoCantandoATodaAGente();
    }

    public static void eDizeLoCantandoATodaAGente() {
        System.out.println("E dizê-lo cantando a toda a gente");
        eEAmarTeAssimPerdidamente2();
        EESeresAlmaESangueEVidaEmMim.eESeresAlmaESangueEVidaEmMim();
        EESeresAlmaESangueEVidaEmMim.eDizeLoCantandoATodaAGente();
        EESeresAlmaESangueEVidaEmMim.serPoetaESerMaisAlto();
        EESeresAlmaESangueEVidaEmMim.eSerMaiorDoQueOsHomens();
        EESeresAlmaESangueEVidaEmMim.morderComoQuemBeija();
        EESeresAlmaESangueEVidaEmMim.eSerMendigoEDarComoQuemSeja();
        EESeresAlmaESangueEVidaEmMim.reiDoReinoDeAquemEDeAlemDor();
        EESeresAlmaESangueEVidaEmMim.eTerDeMilDesejosOEsplendor();
        // Aqui ja nao e a versao de depuracao.
        ENaoSaberSequerQueSeDeseja.eNaoSaberSequerQueSeDeseja(true);
    }

    public static void eEAmarTeAssimPerdidamente2() {
        System.out.println("E é amar-te, assim, perdidamente");
    }
}
