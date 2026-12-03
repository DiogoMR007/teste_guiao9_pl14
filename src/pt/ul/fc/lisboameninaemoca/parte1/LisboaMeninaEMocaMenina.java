package pt.ul.fc.lisboameninaemoca.parte1;

import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Funções do módulo parte1. */
public class LisboaMeninaEMocaMenina {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        System.out.println("Pregão que me traz à porta, ternura");
        cidadeAPontoLuzBordada();
        toalhaABeiraMarEstendida();
        NoTerreiroEuPassoPorTi.quandoUmPomboTeOlhaSorri();
        NoTerreiroEuPassoPorTi.esMulherDaRua();
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 38 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
        lisboaMeninaEMocaAmada();
        NoTerreiroEuPassoPorTi.masDaGracaEuVejoTeNua();
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
        cidadeMulherDaMinhaVida();
        // Este atraso serve apenas para testar. Mudar para 0 quando acabarem os testes, senão fica
        // tudo lentíssimo!
        NoTerreiroEuPassoPorTi.noTerreiroEuPassoPorTi(1000 * 5);
    }

    public static void cidadeMulherDaMinhaVida() {
        // Removi o atraso de teste que estava aqui
        System.out.println("Cidade, mulher da minha vida");
    }
}
