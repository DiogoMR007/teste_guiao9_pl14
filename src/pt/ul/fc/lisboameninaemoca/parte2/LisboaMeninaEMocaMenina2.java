package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaMeninaEMocaMenina2 {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
        pregaoQueMeTrazAPortaTernura();
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        System.out.println("Pregão que me traz à porta, ternura");
        // Codigo de depuracao: nao corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 87_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        cidadeAPontoLuzBordada();
        toalhaABeiraMarEstendida();
        lisboaMeninaEMocaAmada();
        cidadeMulherDaMinhaVida();
        LisboaNoMeuAmorDeitada.lisboaNoMeuAmorDeitada();
        // Ainda nao mudei esta chamada para modoRapido = true. Assim demora
        // uma eternidade...
        LisboaNoMeuAmorDeitada.cidadePorMinhasMaosDespida();
        LisboaNoMeuAmorDeitada.lisboaMeninaEMocaAmada();
        LisboaNoMeuAmorDeitada.cidadeMulherDaMinhaVida();
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        System.out.println("Cidade, mulher da minha vida");
    }
}
