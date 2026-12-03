package pt.ul.fc.semprebem.parte3;

/** Funções do módulo parte3. */
public class AiEuNaoMePossoQueixar2 {

    public static void aiEuNaoMePossoQueixar() {
        System.out.println("(Ai eu não me posso queixar)");
        deixaAFicarEntao();
    }

    public static void deixaAFicarEntao() {
        System.out.println("Deixa-a ficar então");
        haGenteQueAndaAPassarPior();
        euNaoMePossoQueixar();
    }

    public static void haGenteQueAndaAPassarPior() {
        System.out.println("Há gente que anda a passar pior");
    }

    public static void euNaoMePossoQueixar() {
        System.out.println("Eu não me posso queixar");
        aiEuNaoMePossoQueixar2();
    }

    public static void aiEuNaoMePossoQueixar2() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("(Ai eu não me posso queixar)");
    }

    public static void aMinhaIrmaPraQuemEuVivo() {
        System.out.println("A minha irmã p'ra quem eu vivo");
        nuncaVaiArrancarEEPorIssoQueAguento();
        euNaoMePossoMais();
    }

    public static void nuncaVaiArrancarEEPorIssoQueAguento() {
        System.out.println("Nunca vai arrancar e é por isso que aguento");
    }

    public static void euNaoMePossoMais() {
        System.out.println("Eu não me posso mais");
        FicarPartir.ficarPartir();
    }
}
