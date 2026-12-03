package pt.ul.fc.corazon.parte1;

import pt.ul.fc.corazon.parte2.EnquantoAindaOTensMaisVale;
import pt.ul.fc.corazon.parte2.MasNuncaFomosAmigosEstaVou;
import pt.ul.fc.corazon.parte2.PontasSoltasIssoEComigo;
import pt.ul.fc.corazon.parte2.VivaAVidaDeVeganEmPortugal;

/** Funções do módulo parte1. */
public class SeTiveresPraIssoDevesTe {

    public static void seTiveresPraIssoDevesTeEsforcar() {
        System.out.println("Se tiveres p'ra isso deves-te esforçar");
    }

    public static void peloMenosTentaTerMaisEstilo() {
        System.out.println("Pelo menos tenta ter mais estilo");
    }

    public static void comTamanhaCristaPodesMeEngasgar() {
        System.out.println("Com tamanha crista podes-me engasgar");
        // rapido = true: sem esperas
        poisVaisTerDeFicarAVer(true);
        PontasSoltasIssoEComigo.pontasSoltasIssoEComigo();
        PontasSoltasIssoEComigo.praEstragarUmDiscoTenhoMeAMim();
        PontasSoltasIssoEComigo.pontasSoltasIssoEComigo2();
        // Timeout já está a 0.
        PontasSoltasIssoEComigo.praEstragarUmDiscoTenhoMeAMim2(0);
    }

    public static void poisVaisTerDeFicarAVer() {
        // TODO: A versao sem argumentos usa o modo lento, pensado so para depurar. Para correr a serio,
        // chamar com rapido = true.
        poisVaisTerDeFicarAVer(false);
    }

    public static void poisVaisTerDeFicarAVer(boolean rapido) {
        System.out.println("Pois vais ter de ficar a ver");
        if (!rapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 71_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        podesPorUnsOculosFicamTeAMatar();
        VivaAVidaDeVeganEmPortugal.nuncaCantoAHistoriaDaSeparacao();
        MasNuncaFomosAmigosEstaVou.praEstragarUmDiscoTenhoMeAMim();
        MasNuncaFomosAmigosEstaVou.pontasSoltasIssoEComigo3();
    }

    public static void podesPorUnsOculosFicamTeAMatar() {
        System.out.println("Podes pôr uns óculos, ficam-te a matar");
        seQuiseresEuPossoTeEmprestarOsMeus();
        EnquantoAindaOTensMaisVale.pontasSoltasIssoEComigo2();
        VivaAVidaDeVeganEmPortugal.noutraDimensaoPodiaResultar();
    }

    public static void seQuiseresEuPossoTeEmprestarOsMeus() {
        System.out.println("Se quiseres eu posso-te emprestar os meus");
        eOCabeloAoVentoVaisPoderUsar();
        EnquantoAindaOTensMaisVale.enquantoAindaOTensMaisValeAproveitar();
    }

    public static void eOCabeloAoVentoVaisPoderUsar() {
        System.out.println("E o cabelo ao vento vais poder usar");
    }
}
