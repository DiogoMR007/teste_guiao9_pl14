package pt.ul.fc.madrugada.parte2;

/** Funções do módulo parte2. */
public class VouSimplificarFicoSempreQue {

    public static void vouSimplificarFicoSempreQuePedes() {
        System.out.println("Vou simplificar, fico sempre que pedes");
        masIssoVaiMudarSeTuQuiseres();
    }

    public static void masIssoVaiMudarSeTuQuiseres() {
        System.out.println("Mas isso vai mudar se tu quiseres");
        // Pausa curta, nao faz mal...
        euNaoVouHesitarEsTuQuePerdesEhEeh(3);
        entaoSeNaoPercebes();
        vouSimplificarFicoSempreQuePedes2();
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void euNaoVouHesitarEsTuQuePerdesEhEeh(long pausaMs) {
        System.out.println("Eu não vou hesitar, és tu que perdes (Eh-eeh)");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void entaoSeNaoPercebes() {
        System.out.println("Então se não percebes");
    }

    public static void vouSimplificarFicoSempreQuePedes2() {
        System.out.println("Vou simplificar, fico sempre que pedes");
    }

    public static void masIssoVaiMudarSeTuQuiseres2() {
        System.out.println("Mas isso vai mudar se tu quiseres");
    }

    public static void euNaoVouHesitarEsTuQuePerdes() {
        System.out.println("Eu não vou hesitar, és tu que perdes");
        entaoSeNaoPercebes2();
    }

    public static void entaoSeNaoPercebes2() {
        System.out.println("Então se não percebes");
        VouSimplificarFicoSempreQue2.vouSimplificarFicoSempreQuePedes();
        VouSimplificarFicoSempreQue2.masIssoVaiMudarSeTuQuiseres();
        VouSimplificarFicoSempreQue2.euNaoVouHesitarEsTuQuePerdes();
    }
}
