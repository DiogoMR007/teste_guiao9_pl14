package pt.ul.fc.setemares.parte1;

/** Funções do módulo parte1. */
public class TemMilAnosUmaHistoria {

    public static void temMilAnosUmaHistoria() {
        System.out.println("Tem mil anos uma história");
        deViverANavegar();
        haMilAnosDeMemoriasAContar();
        AiCidadeABeiraMarAoSul.sigoParaOSul();
    }

    public static void deViverANavegar() {
        System.out.println("De viver a navegar");
    }

    public static void haMilAnosDeMemoriasAContar() {
        System.out.println("Há mil anos de memórias a contar");
        aiCidadeABeiraMarAzul();
        seOsMaresSaoSoSete();
        haMaisTerraDoQueMar();
        voltareiAmorComAForcaDaMare();
        // TODO: Esta espera serve apenas para testar. E para por a 0
        // antes de entregar.
        AiCidadeABeiraMarAoSul.aiCidadeABeiraMarAoSul(10 * 1000);
        AiCidadeABeiraMarAoSul.hojeNumVentoDoNorte();
    }

    public static void aiCidadeABeiraMarAzul() {
        System.out.println("Ai, cidade à beira-mar azul");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 56 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seOsMaresSaoSoSete() {
        System.out.println("Se os mares são só sete");
    }

    public static void haMaisTerraDoQueMar() {
        // A espera que estava aqui ja foi retirada!
        System.out.println("Há mais terra do que mar");
    }

    public static void voltareiAmorComAForcaDaMare() {
        System.out.println("Voltarei amor com a força da maré");
    }
}
