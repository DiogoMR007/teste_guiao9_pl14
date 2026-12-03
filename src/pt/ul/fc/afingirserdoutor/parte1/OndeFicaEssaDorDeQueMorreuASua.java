package pt.ul.fc.afingirserdoutor.parte1;

/** Funções do módulo parte1. */
public class OndeFicaEssaDorDeQueMorreuASua {

    public static void ondeFicaEssaDorDeQueMorreuASuaMae() {
        System.out.println("Onde fica essa dor, de que morreu a sua mãe?");
    }

    public static void qualOAnoEQualAEstacaoOftalmo() {
        System.out.println("Qual o ano, e qual a estação (oftalmo)");
    }

    public static void praDepoisChegarAOsceENaoTerInformacao() {
        System.out.println("Pra depois chegar à OSCE e não ter informação");
        ortoNaUrgenciaEOTutorFugiu();
        oBlocoNemMeViu();
        qualALeucemiaOuArritmia();
    }

    public static void ortoNaUrgenciaEOTutorFugiu() {
        System.out.println("Orto na urgência, e o tutor fugiu");
    }

    public static void oBlocoNemMeViu() {
        System.out.println("O Bloco nem me viu");
    }

    public static void qualALeucemiaOuArritmia() {
        System.out.println("Qual a leucemia ou arritmia");
        // Atenção: Este ciclo de espera serve apenas para imitar um calculo demorado. Tem de ser removido
        // antes de entregar. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void queNoTesteSaiu() {
        System.out.println("Que no teste saiu");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ManchasSinaisTodasIguais.manchasSinaisTodasIguais();
    }
}
