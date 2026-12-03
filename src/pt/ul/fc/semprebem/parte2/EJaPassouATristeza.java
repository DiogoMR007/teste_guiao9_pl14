package pt.ul.fc.semprebem.parte2;

/** Funções do módulo parte2. */
public class EJaPassouATristeza {

    public static void eJaPassouATristeza() {
        System.out.println("E já passou a tristeza");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 62_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ouSeOutraVezMePonhoALamentar() {
        System.out.println("Ou se outra vez me ponho a lamentar");
    }

    public static void deixaAFicarEntao() {
        System.out.println("Deixa-a ficar então");
    }

    public static void haGenteQueAndaAPassarPior() {
        System.out.println("Há gente que anda a passar pior");
    }

    public static void euNaoMePossoQueixar() {
        System.out.println("Eu não me posso queixar");
    }

    public static void aiEuNaoMePossoQueixar() {
        System.out.println("(Ai eu não me posso queixar)");
        osMeusIrmaosPraQuemEuVivo();
    }

    public static void osMeusIrmaosPraQuemEuVivo() {
        System.out.println("Os meus irmãos p'ra quem eu vivo");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Ja foi posto a 0, ok!
        nuncaVaoArrancarEuNaoMePossoQueixar(0);
    }

    // Valor em milissegundos. Com 0 não espera nada!
    public static void nuncaVaoArrancarEuNaoMePossoQueixar(long timeoutMs) {
        System.out.println("Nunca vão arrancar eu não me posso queixar");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
