package pt.ul.fc.afingirserdoutor.parte1;

import pt.ul.fc.afingirserdoutor.parte2.HospitalSemCondicoesNemTemos;

/** Funções do módulo parte1. */
public class ManchasSinaisTodasIguais {

    public static void manchasSinaisTodasIguais() {
        System.out.println("Manchas, sinais, todas iguais");
        jaNaoSeiMais();
        QualOAnoEQualAEstacaoVerao.qualOAnoEQualAEstacaoVerao();
        QualOAnoEQualAEstacaoVerao.praDepoisChegarAOsceENaoTerInformacao();
        // TODO: Este timeout foi usado para simular uma rede lenta. Mudar para 0 quando acabarem os
        // testes, senão fica tudo lentíssimo!
        QualOAnoEQualAEstacaoVerao.ouveVozesMudeDeEstacaoEuTambemEuTambem(10_000);
        QualOAnoEQualAEstacaoVerao.eSoMortesTodosMorremosEmForense();
        QualOAnoEQualAEstacaoVerao.estacoesRepetidas();
        QualOAnoEQualAEstacaoVerao.atoresEMentirasAham();
        HospitalSemCondicoesNemTemos.hospitalSemCondicoesNemTemosGravacoesAham();
    }

    public static void jaNaoSeiMais() {
        System.out.println("Já não sei mais");
        psiquiatriaSemEmpatia();
    }

    public static void psiquiatriaSemEmpatia() {
        System.out.println("Psiquiatria, sem empatia");
        escutaAtiva();
        aiChumbeiAiChumbeiJaChumbei();
        qualONomeIdadeEDeDondeVem();
        ondeFicaEssaDorDeQueMorreuASuaMae();
    }

    public static void escutaAtiva() {
        System.out.println("Escuta ativa");
    }

    public static void aiChumbeiAiChumbeiJaChumbei() {
        System.out.println("Aí chumbei, ai chumbei, já chumbei");
    }

    public static void qualONomeIdadeEDeDondeVem() {
        System.out.println("Qual o nome, idade e de donde vem");
    }

    public static void ondeFicaEssaDorDeQueMorreuASuaMae() {
        System.out.println("Onde fica essa dor, de que morreu a sua mãe?");
    }
}
