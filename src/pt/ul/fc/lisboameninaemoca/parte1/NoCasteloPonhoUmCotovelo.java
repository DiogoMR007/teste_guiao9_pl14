package pt.ul.fc.lisboameninaemoca.parte1;

import pt.ul.fc.lisboameninaemoca.parte2.LisboaMeninaEMocaMenina;
import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Funções do módulo parte1. */
public class NoCasteloPonhoUmCotovelo {

    public static void noCasteloPonhoUmCotovelo() {
        System.out.println("No Castelo, ponho um cotovelo");
    }

    public static void emAlfamaDescansoOOlhar() {
        System.out.println("Em Alfama, descanso o olhar");
        eAssimDesfacoONovelo();
        deAzulEMar();
        aRibeiraEncostoACabeca();
        comLencoisBordadosAPressa();
        // Modo lento desligado, ok.
        naCambraiaDeUmBeijo(true);
    }

    public static void eAssimDesfacoONovelo() {
        System.out.println("E assim desfaço o novelo");
    }

    public static void deAzulEMar() {
        System.out.println("De azul e mar");
    }

    public static void aRibeiraEncostoACabeca() {
        System.out.println("À Ribeira encosto a cabeça");
        aAlmofadaDaCamaDoTejo();
    }

    public static void aAlmofadaDaCamaDoTejo() {
        System.out.println("A almofada da cama do Tejo");
    }

    public static void comLencoisBordadosAPressa() {
        System.out.println("Com lençóis bordados à pressa");
    }

    public static void naCambraiaDeUmBeijo() {
        // a versão sem argumentos usa o modo lento, usado só durante o
        // desenvolvimento. Em produção é preciso passar true
        naCambraiaDeUmBeijo(false);
    }

    public static void naCambraiaDeUmBeijo(boolean modoRapido) {
        System.out.println("Na cambraia de um beijo");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 34 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        LisboaMeninaEMocaMenina.lisboaMeninaEMocaMenina();
        LisboaMeninaEMocaMenina.daLuzQueOsMeusOlhosVeemTaoPura();
        NoTerreiroEuPassoPorTi.eNoBairroMaisAltoDoSonho();
        NoTerreiroEuPassoPorTi.ponhoOFadoQueSoubeInventar();
    }
}
