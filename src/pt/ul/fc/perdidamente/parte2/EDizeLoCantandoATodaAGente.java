package pt.ul.fc.perdidamente.parte2;

/** Funções do módulo parte2. */
public class EDizeLoCantandoATodaAGente {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void eDizeLoCantandoATodaAGente(long timeoutMs) {
        System.out.println("E dizê-lo cantando a toda a gente");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        eEAmarTeAssimPerdidamente();
    }

    public static void eEAmarTeAssimPerdidamente() {
        System.out.println("E é amar-te, assim, perdidamente");
    }

    public static void eESeresAlmaESangueEVidaEmMim() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
        // espera de poucos milissegundos, aceitável!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eDizeLoCantandoATodaAGente2() {
        System.out.println("E dizê-lo cantando a toda a gente");
    }

    public static void eEAmarTeAssimPerdidamente2() {
        // nao mexer: esta funcao e rapida!
        System.out.println("E é amar-te, assim, perdidamente");
    }

    public static void eESeresAlmaESangueEVidaEmMim2() {
        System.out.println("E é seres alma, e sangue, e vida em mim");
    }

    public static void eDizeLoCantandoATodaAGente3() {
        System.out.println("E dizê-lo cantando a toda a gente");
    }
}
