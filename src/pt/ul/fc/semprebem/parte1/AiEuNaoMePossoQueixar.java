package pt.ul.fc.semprebem.parte1;

import pt.ul.fc.semprebem.parte2.EJaPassouATristeza;

/** Funções do módulo parte1. */
public class AiEuNaoMePossoQueixar {

    public static void aiEuNaoMePossoQueixar() {
        System.out.println("(Ai eu não me posso queixar)");
    }

    public static void aMinhaIrmaPraQuemEuVivo() {
        System.out.println("A minha irmã p'ra quem eu vivo");
    }

    public static void nuncaVaiArrancarEEPorIssoQueAguento() {
        System.out.println("Nunca vai arrancar e é por isso que aguento");
    }

    public static void euNaoMePossoMaisQueixar() {
        System.out.println("Eu não me posso mais queixar");
    }

    public static void terGenteEmVoltaDaMesa() {
        System.out.println("Ter gente em volta da mesa");
        aCantarEstaCancao();
        queESobreAMinhaFraqueza();
        aDorDoMeuCoracao();
        EAPerguntaQueEuFaco.eAPerguntaQueEuFaco();
        // ainda nao mudei esta chamada para rapido = true. Nao esquecer de mudar antes
        // de correr!
        EAPerguntaQueEuFaco.eSeVouTerACerteza();
        EJaPassouATristeza.aiEuNaoMePossoQueixar();
    }

    public static void aCantarEstaCancao() {
        System.out.println("A cantar esta canção");
    }

    public static void queESobreAMinhaFraqueza() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("Que é sobre a minha fraqueza");
    }

    public static void aDorDoMeuCoracao() {
        System.out.println("A dor do meu coração");
    }
}
