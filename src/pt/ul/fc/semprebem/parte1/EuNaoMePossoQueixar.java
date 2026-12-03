package pt.ul.fc.semprebem.parte1;

/** Funções do módulo parte1. */
public class EuNaoMePossoQueixar {

    public static void euNaoMePossoQueixar() {
        System.out.println("Eu não me posso queixar");
    }

    public static void aiEuNaoMePossoQueixar() {
        System.out.println("(Ai eu não me posso queixar).");
    }

    public static void osMeusIrmaosPraQuemEuVivo() {
        System.out.println("Os meus irmãos p'ra quem eu vivo");
        nuncaVaoArrancarEuNaoMePossoQueixar();
        aiEuNaoMePossoQueixar2();
    }

    public static void nuncaVaoArrancarEuNaoMePossoQueixar() {
        // Não mexer: esta função é rápida.
        System.out.println("Nunca vão arrancar eu não me posso queixar.");
    }

    public static void aiEuNaoMePossoQueixar2() {
        System.out.println("(Ai eu não me posso queixar)");
    }

    public static void deixaAFicarEntao() {
        System.out.println("Deixa-a ficar então");
    }

    public static void haGenteQueAndaAPassarPior() {
        // Antes havia aqui um timeout; ja foi removido!
        System.out.println("Há gente que anda a passar pior");
        euNaoMePossoQueixar2();
        AiEuNaoMePossoQueixar.aiEuNaoMePossoQueixar();
        AiEuNaoMePossoQueixar.aMinhaIrmaPraQuemEuVivo();
        AiEuNaoMePossoQueixar.nuncaVaiArrancarEEPorIssoQueAguento();
        AiEuNaoMePossoQueixar.euNaoMePossoMaisQueixar();
    }

    public static void euNaoMePossoQueixar2() {
        System.out.println("Eu não me posso queixar");
    }
}
