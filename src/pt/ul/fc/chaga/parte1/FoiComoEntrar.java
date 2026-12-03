package pt.ul.fc.chaga.parte1;

import pt.ul.fc.chaga.parte2.ParaTiNemFoiViver;

/** Funções do módulo parte1. */
public class FoiComoEntrar {

    public static void foiComoEntrar() {
        System.out.println("Foi como entrar");
    }

    public static void foiComoArder() {
        System.out.println("Foi como arder");
    }

    public static void paraTiNemFoiViver() {
        System.out.println("Para ti nem foi viver");
    }

    public static void foiMudarOMundo() {
        System.out.println("Foi mudar o mundo");
        semPensarEmMim();
        eEsOQueEleMeEnsinou();
        ParaTiNemFoiViver.masOTempoAtePassou();
        ParaTiNemFoiViver.eEsOQueEleMeEnsinou();
        ParaTiNemFoiViver.umaChagaPraLembrarQueHaUmFim();
        ParaTiNemFoiViver.umaChagaPraLembrarQueHaUmFim2();
    }

    public static void semPensarEmMim() {
        System.out.println("Sem pensar em mim");
        masOTempoAtePassou();
    }

    public static void masOTempoAtePassou() {
        System.out.println("Mas o tempo até passou");
    }

    public static void eEsOQueEleMeEnsinou() {
        System.out.println("E és o que ele me ensinou");
        UmaChagaPraLembrarQueHaUmFim.umaChagaPraLembrarQueHaUmFim();
        UmaChagaPraLembrarQueHaUmFim.dizSemQuererPouparMeuCorpo();
        // Modo de depuracao ainda ligado nesta chamada.
        TaoCapazETaoMaior.semMatarONossoAmor();
        // Modo lento desligado, ok.
        TaoCapazETaoMaior.naoAcharQueOMundoFeitoParaNos(true);
        TaoCapazETaoMaior.foiComoArder();
    }
}
