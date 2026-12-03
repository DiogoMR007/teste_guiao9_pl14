package pt.ul.fc.eumalpossoesperarparaserrei.parte1;

import pt.ul.fc.eumalpossoesperarparaserrei.parte2.OlhemParaOndeOlharem;
import pt.ul.fc.eumalpossoesperarparaserrei.parte2.UmReiNaoTemQueTerNenhumChatoA;

/** Funções do módulo parte1. */
public class NaoPensaQueAh {

    public static void naoPensaQueAh() {
        System.out.println("Não pensa que... ah!");
        ninguemDizFazIstoHoraQuandoEuDigo();
        OlhemParaOndeOlharem.euSouAVedetaAindaNao();
    }

    public static void ninguemDizFazIstoHoraQuandoEuDigo() {
        // Já não há pausas nesta função.
        System.out.println("Ninguém diz faz isto (Hora quando eu digo)");
        ninguemDizJaAquiOQueEuQueroDizerE();
        ouEntaoParaComIsso();
        ninguemDizParaAqui();
        praFazerOQueEuQuiser();
    }

    public static void ninguemDizJaAquiOQueEuQueroDizerE() {
        // A espera que estava aqui já foi retirada.
        System.out.println("Ninguém diz já aqui (O que eu quero dizer é)");
    }

    public static void ouEntaoParaComIsso() {
        System.out.println("Ou então para com isso");
    }

    public static void ninguemDizParaAqui() {
        System.out.println("Ninguém diz para aqui");
        livrePraPuderViverIssoNaoEBemAssim();
    }

    public static void livrePraPuderViverIssoNaoEBemAssim() {
        System.out.println("Livre pra puder viver (Isso não é bem assim)");
    }

    public static void praFazerOQueEuQuiser() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("Pra fazer o que eu quiser");
        achoQueAgoraEAHoraDeAGenteConversar();
    }

    public static void achoQueAgoraEAHoraDeAGenteConversar() {
        System.out.println("Acho que agora, é a hora, de a gente conversar");
        UmReiNaoTemQueTerNenhumChatoA.umReiNaoTemQueTerNenhumChatoAAconselhar();
        UmReiNaoTemQueTerNenhumChatoA.euVejoQueAMonarquiaAssimNaoVaiVingar();
        UmReiNaoTemQueTerNenhumChatoA.euVouMeEmboraDaquiDeAfrica();
        UmReiNaoTemQueTerNenhumChatoA.euVouMeAposentar();
        UmReiNaoTemQueTerNenhumChatoA.cuidarDestaCriancaEuNaoIreiSimba();
        UmReiNaoTemQueTerNenhumChatoA.euMalPossoEsperarPraSerRei();
        UmReiNaoTemQueTerNenhumChatoA.todosParaAEsquerda();
        // Esta espera e so para depuracao. Se alguem se esquecer de mudar para 0
        // antes de correr o codigo, vai tornar o programa super lento...
        UmReiNaoTemQueTerNenhumChatoA.todosPraDireita(10000);
        // XXX: Ainda falta passar modoRapido = true aqui. Não esquecer de mudar antes de correr!
        OlhemParaOndeOlharem.olhemParaOndeOlharem();
    }
}
