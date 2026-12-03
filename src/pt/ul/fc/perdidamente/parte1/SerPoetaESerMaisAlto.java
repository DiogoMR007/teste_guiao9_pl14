package pt.ul.fc.perdidamente.parte1;

import pt.ul.fc.perdidamente.parte2.EDizeLoCantandoATodaAGente;
import pt.ul.fc.perdidamente.parte2.ENaoSaberSequerQueSeDeseja;
import pt.ul.fc.perdidamente.parte2.ETerGarrasEAsasDeCondor;

/** Funções do módulo parte1. */
public class SerPoetaESerMaisAlto {

    public static void serPoetaESerMaisAlto() {
        System.out.println("Ser poeta é ser mais alto");
        eSerMaiorDoQueOsHomens();
        morderComoQuemBeija();
        ENaoSaberSequerQueSeDeseja.eEAmarTeAssimPerdidamente2();
        EDizeLoCantandoATodaAGente.eEAmarTeAssimPerdidamente();
        EDizeLoCantandoATodaAGente.eDizeLoCantandoATodaAGente3();
    }

    public static void eSerMaiorDoQueOsHomens() {
        System.out.println("É ser maior do que os homens");
    }

    public static void morderComoQuemBeija() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("Morder como quem beija");
        eSerMendigoEDarComoQuemSeja();
        ETerGarrasEAsasDeCondor.eCondensarOMundoNumSoGrito();
        ENaoSaberSequerQueSeDeseja.eTerCaDentroUmAstroQueFlameja();
        ENaoSaberSequerQueSeDeseja.eTerGarrasEAsasDeCondor();
        ENaoSaberSequerQueSeDeseja.eEAmarTeAssimPerdidamente();
        ENaoSaberSequerQueSeDeseja.eSeresAlmaESangueEVidaEmMim();
        // ja foi posto a 0, ok.
        ENaoSaberSequerQueSeDeseja.eDizeLoCantandoATodaAGente(0);
    }

    public static void eSerMendigoEDarComoQuemSeja() {
        System.out.println("É ser mendigo e dar como quem seja");
        reiDoReinoDeAquemEDeAlemDor();
        eTerDeMilDesejosOEsplendor();
    }

    public static void reiDoReinoDeAquemEDeAlemDor() {
        System.out.println("Rei do reino de Aquém e de Além-Dor");
    }

    public static void eTerDeMilDesejosOEsplendor() {
        System.out.println("É ter de mil desejos o esplendor");
        eNaoSaberSequerQueSeDeseja();
    }

    public static void eNaoSaberSequerQueSeDeseja() {
        System.out.println("E não saber sequer que se deseja");
        // so espera em modo de depuracao (desligado)...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 78000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        eTerCaDentroUmAstroQueFlameja();
        ETerGarrasEAsasDeCondor.eTerGarrasEAsasDeCondor();
        // Chamada sem argumentos = modo lento. Não esquecer de mudar antes de correr!
        ETerGarrasEAsasDeCondor.eTerFomeETerSedeDeInfinito();
        ETerGarrasEAsasDeCondor.porElmoAsManhasDeOiroEDeCetim();
    }

    public static void eTerCaDentroUmAstroQueFlameja() {
        System.out.println("É ter cá dentro um astro que flameja");
    }
}
