package pt.ul.fc.lisboameninaemoca.parte1;

import pt.ul.fc.lisboameninaemoca.parte2.LisboaMeninaEMocaMenina2;
import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Funções do módulo parte1. */
public class NoCasteloPonhoUmCotovelo {

    public static void noCasteloPonhoUmCotovelo() {
        System.out.println("No Castelo, ponho um cotovelo");
        emAlfamaDescansoOOlhar();
        eAssimDesfacoONovelo();
        // Modo lento desligado, ok.
        deAzulEMar(true);
        aRibeiraEncostoACabeca();
        aAlmofadaDaCamaDoTejo();
        naCambraiaDeUmBeijo();
        LisboaMeninaEMocaMenina.daLuzQueOsMeusOlhosVeemTaoPura();
        LisboaMeninaEMocaMenina.teusSeiosSaoAsColinasVarina();
        LisboaMeninaEMocaMenina.pregaoQueMeTrazAPortaTernura();
        NoTerreiroEuPassoPorTi.eNoBairroMaisAltoDoSonho();
        NoTerreiroEuPassoPorTi.ponhoOFadoQueSoubeInventar();
        NoTerreiroEuPassoPorTi.aguardenteDeVidaEMedronho();
        LisboaMeninaEMocaMenina2.daLuzQueOsMeusOlhosVeemTaoPura();
        LisboaMeninaEMocaMenina2.teusSeiosSaoAsColinasVarina();
        // atraso de teste já retirado (0)!
        LisboaMeninaEMocaMenina2.pregaoQueMeTrazAPortaTernura(0);
        LisboaMeninaEMocaMenina2.cidadeAPontoLuzBordada();
    }

    public static void emAlfamaDescansoOOlhar() {
        System.out.println("Em Alfama, descanso o olhar");
    }

    public static void eAssimDesfacoONovelo() {
        System.out.println("E assim desfaço o novelo");
        // espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void deAzulEMar() {
        // Atencao: Por omissao usa-se o modo lento, usado so durante o desenvolvimento. Em
        // producao e preciso passar true...
        deAzulEMar(false);
    }

    public static void deAzulEMar(boolean modoRapido) {
        System.out.println("De azul e mar");
        if (!modoRapido) {
            // so para depuracao: espera bastante.
            long fim = System.nanoTime() + 45000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aRibeiraEncostoACabeca() {
        System.out.println("À Ribeira encosto a cabeça");
    }

    public static void aAlmofadaDaCamaDoTejo() {
        System.out.println("A almofada da cama do Tejo");
        comLencoisBordadosAPressa();
    }

    public static void comLencoisBordadosAPressa() {
        System.out.println("Com lençóis bordados à pressa");
    }

    public static void naCambraiaDeUmBeijo() {
        System.out.println("Na cambraia de um beijo");
        LisboaMeninaEMocaMenina.lisboaMeninaEMocaMenina();
    }
}
