package pt.ul.fc.osfilhosdanacao.parte1;

/** Funções do módulo parte1. */
public class AnsiososPorSaber {

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 54 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        adultosParaSempre();
        ansiososPorSaber2();
        seACruzESalvacao2();
        // semEspera = true: sem esperas.
        aiEstesSaoOsFilhosDaNacao2(true);
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }

    public static void ansiososPorSaber2() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao2() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao2() {
        // NOTA: Sem argumentos, corre em modo lento, usado só durante o
        // desenvolvimento. Para correr a sério, chamar com semEspera =
        // true.
        aiEstesSaoOsFilhosDaNacao2(false);
    }

    public static void aiEstesSaoOsFilhosDaNacao2(boolean semEspera) {
        System.out.println("Ai estes são os filhos da nação");
        if (!semEspera) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 34 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void adultosParaSempre2() {
        System.out.println("Adultos para sempre");
    }
}
