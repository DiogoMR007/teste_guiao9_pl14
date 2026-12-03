package pt.ul.fc.chaga.parte2;

/** Funções do módulo parte2. */
public class ParaTiNemFoiViver {

    public static void paraTiNemFoiViver() {
        System.out.println("Para ti nem foi viver");
        // Pausa curtissima, nao e problema!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void foiMudarOMundoSemPensarEmMim() {
        System.out.println("Foi mudar o mundo sem pensar em mim");
    }

    public static void masOTempoAtePassou() {
        System.out.println("Mas o tempo até passou");
    }

    public static void eEsOQueEleMeEnsinou() {
        System.out.println("E és o que ele me ensinou");
    }

    public static void umaChagaPraLembrarQueHaUmFim() {
        System.out.println("Uma chaga p'ra lembrar que há um fim");
    }

    public static void umaChagaPraLembrarQueHaUmFim2() {
        System.out.println("Uma chaga p'ra lembrar que há um fim");
    }
}
