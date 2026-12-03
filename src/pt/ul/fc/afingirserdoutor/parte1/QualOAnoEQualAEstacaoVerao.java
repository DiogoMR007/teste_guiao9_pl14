package pt.ul.fc.afingirserdoutor.parte1;

/** Funções do módulo parte1. */
public class QualOAnoEQualAEstacaoVerao {

    public static void qualOAnoEQualAEstacaoVerao() {
        System.out.println("Qual o ano, e qual a estação (verão)");
    }

    public static void praDepoisChegarAOsceENaoTerInformacao() {
        System.out.println("Pra depois chegar à OSCE e não ter informação");
    }

    // timeoutMs em ms; 0 desliga a espera.
    public static void ouveVozesMudeDeEstacaoEuTambemEuTambem(long timeoutMs) {
        System.out.println("Ouve vozes? (mude de estação) (Eu também! Eu também!)");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eSoMortesTodosMorremosEmForense() {
        System.out.println("É só mortes (todos morremos em forense)");
    }

    public static void estacoesRepetidas() {
        System.out.println("Estações Repetidas");
    }

    public static void atoresEMentirasAham() {
        System.out.println("Atores e mentiras (aham)");
        aiChumbeiAiChumbeiJaChumbei();
    }

    public static void aiChumbeiAiChumbeiJaChumbei() {
        System.out.println("Aí chumbei, ai chumbei, já chumbei");
    }
}
