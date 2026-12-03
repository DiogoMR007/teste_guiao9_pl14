package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaMeninaEMocaMenina {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
        teusSeiosSaoAsColinasVarina();
        cidadeAPontoLuzBordada();
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
        pregaoQueMeTrazAPortaTernura();
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        System.out.println("Pregão que me traz à porta, ternura");
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
        toalhaABeiraMarEstendida();
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
        lisboaMeninaEMocaAmada();
        // Timeout ja esta a 0.
        cidadeMulherDaMinhaVida(0);
        NoTerreiroEuPassoPorTi.noTerreiroEuPassoPorTi();
        NoTerreiroEuPassoPorTi.masDaGracaEuVejoTeNua();
        NoTerreiroEuPassoPorTi.quandoUmPomboTeOlhaSorri();
        NoTerreiroEuPassoPorTi.esMulherDaRua();
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)
    public static void cidadeMulherDaMinhaVida(long timeoutMs) {
        System.out.println("Cidade, mulher da minha vida");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
