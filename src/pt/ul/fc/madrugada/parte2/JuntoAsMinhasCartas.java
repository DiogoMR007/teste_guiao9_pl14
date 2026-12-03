package pt.ul.fc.madrugada.parte2;

/** Funções do módulo parte2. */
public class JuntoAsMinhasCartas {

    public static void juntoAsMinhasCartas() {
        System.out.println("Junto as minhas cartas");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void pensandoBemNasAspas(long pausaMs) {
        System.out.println("Pensando bem nas aspas");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        aLuzDoDiaAindaQueroVerQueroVR();
    }

    public static void aLuzDoDiaAindaQueroVerQueroVR() {
        // Removi o atraso de teste que estava aqui...
        System.out.println("A luz do dia ainda quero ver (Quero vеr)");
    }

    public static void entaoSeNaoPercebS() {
        System.out.println("Então se não percebеs");
    }

    public static void vouSimplificarFicoSempreQuePedes() {
        System.out.println("Vou simplificar, fico sempre que pedes");
        masIssoVaiMudarSeTuQuiseres();
    }

    public static void masIssoVaiMudarSeTuQuiseres() {
        System.out.println("Mas isso vai mudar se tu quiseres");
        euNaoVouHesitarEsTuQuePerdes();
        entaoSeNaoPercebes();
        VouSimplificarFicoSempreQue.vouSimplificarFicoSempreQuePedes();
        VouSimplificarFicoSempreQue.masIssoVaiMudarSeTuQuiseres2();
        VouSimplificarFicoSempreQue.euNaoVouHesitarEsTuQuePerdes();
    }

    public static void euNaoVouHesitarEsTuQuePerdes() {
        System.out.println("Eu não vou hesitar és tu que perdes");
    }

    public static void entaoSeNaoPercebes() {
        System.out.println("Então se não percebes");
    }
}
