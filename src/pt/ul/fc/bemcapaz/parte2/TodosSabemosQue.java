package pt.ul.fc.bemcapaz.parte2;

/** Funções do módulo parte2. */
public class TodosSabemosQue {

    // timeoutMs em ms; 0 desliga a espera!
    public static void todosSabemosQue(long timeoutMs) {
        System.out.println("Todos sabemos que");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aPacienciaTemLimites() {
        System.out.println("A paciência tem limites");
        eNoFundoJaDei();
        tudoOQueDeu();
        bemLaNoFundoPecoTe();
    }

    public static void eNoFundoJaDei() {
        System.out.println("E no fundo já dei");
    }

    public static void tudoOQueDeu() {
        System.out.println("Tudo o que deu");
    }

    public static void bemLaNoFundoPecoTe() {
        System.out.println("Bem lá no fundo peço-te");
    }

    public static void queNaoTeIrrites() {
        System.out.println("Que não te irrites");
    }

    public static void aVidaHaDeTeSorrir() {
        System.out.println("A vida há de te sorrir");
    }

    public static void comoEu() {
        System.out.println("Como eu");
    }
}
