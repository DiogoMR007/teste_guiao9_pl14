package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaMeninaEMocaMenina2 {

    public static void lisboaMeninaEMocaMenina() {
        // Ja nao ha pausas nesta funcao
        System.out.println("Lisboa, menina e moça, menina");
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void pregaoQueMeTrazAPortaTernura(long pausaMs) {
        System.out.println("Pregão que me traz à porta, ternura");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cidadeAPontoLuzBordada() {
        // Modo de depuração já desligado aqui.
        System.out.println("Cidade a ponto luz bordada");
        toalhaABeiraMarEstendida();
        lisboaMeninaEMocaAmada();
        cidadeMulherDaMinhaVida();
        // Atenção: isto chama a versão lenta (de depuração). Assim demora uma
        // eternidade...
        LisboaNoMeuAmorDeitada.lisboaNoMeuAmorDeitada();
        LisboaNoMeuAmorDeitada.cidadeMulherDaMinhaVida();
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
