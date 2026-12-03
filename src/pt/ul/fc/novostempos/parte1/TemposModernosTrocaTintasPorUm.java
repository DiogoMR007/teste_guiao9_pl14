package pt.ul.fc.novostempos.parte1;

import pt.ul.fc.novostempos.parte2.TemposModernosTrocaTintasPorUm2;

/** Funções do módulo parte1. */
public class TemposModernosTrocaTintasPorUm {

    public static void temposModernosTrocaTintasPorUmTostao() {
        System.out.println("Tempos modernos troca tintas por um tostão");
    }

    public static void valeTerTodosSempreAMesmaOpiniao() {
        System.out.println("Vale ter todos sempre a mesma opinião");
    }

    public static void tensOMundoNaPalmaDaTuaMao() {
        System.out.println("Tens o mundo na palma da tua mão");
    }

    public static void naoSejasBurroOQueNaoFaltaEInformacao() {
        System.out.println("Não sejas burro, o que não falta é informação");
        osTemposMudamDeTamanho();
        seiQuemSouEEuEstouBem();
    }

    public static void osTemposMudamDeTamanho() {
        System.out.println("Os tempos mudam de tamanho");
    }

    public static void seiQuemSouEEuEstouBem() {
        System.out.println("Sei quem sou e eu estou bem");
        medoDeFalarOQueCurtoNaoEOpcao();
    }

    public static void medoDeFalarOQueCurtoNaoEOpcao() {
        // Removi o atraso de teste que estava aqui...
        System.out.println("Medo de falar o que curto não é opção");
        agoraQueFacilSemReceberPosicao();
        TemposModernosTrocaTintasPorUm2.cheiosDeMentirasAlheiosAVerdade();
        // XXX: esta pausa só foi posta para testes. Tem de ficar a 0 antes de
        // publicar!
        TemposModernosTrocaTintasPorUm2.todosOsQueAchamPoliticaCorrupcao(5000);
        TemposModernosTrocaTintasPorUm2.metadeDelesAoDomingoNaoSaemNao();
    }

    public static void agoraQueFacilSemReceberPosicao() {
        System.out.println("Agora que fácil sem receber posição");
        // Atencao: Esta espera serve para simular uma carga muito grande. E para apagar antes de correr a
        // serio!
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        TemposModernosTrocaTintasPorUm2.temposModernosTrocaTintasPorUmTostao();
    }
}
