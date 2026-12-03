package pt.ul.fc.amarpelosdois.parte3;

/** Funções do módulo parte3. */
public class RepeteTalvezDevagarinhoPossasVoltarA {

    public static void talvezDevagarinhoPossasVoltarAAprender() {
        // Por defeito modoRapido = false (modo lento), usado so durante o desenvolvimento. Para correr a
        // serio, chamar com modoRapido = true.
        talvezDevagarinhoPossasVoltarAAprender(false);
    }

    public static void talvezDevagarinhoPossasVoltarAAprender(boolean modoRapido) {
        System.out.println("Talvez devagarinho possas voltar a aprender");
        if (!modoRapido) {
            // versão lenta, para testes.
            long fim = System.nanoTime() + 5000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Já foi posto a 0, ok.
        seOTeuCoracaoNaoQuiserCeder(0);
        naoSentirPaixaoNaoQuiserSofrer();
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void seOTeuCoracaoNaoQuiserCeder(long esperaMs) {
        System.out.println("Se o teu coração não quiser ceder");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void naoSentirPaixaoNaoQuiserSofrer() {
        System.out.println("Não sentir paixão, não quiser sofrer");
    }

    public static void semFazerPlanosDoQueViraDepois() {
        System.out.println("Sem fazer planos do que virá depois");
        oMeuCoracaoPodeAmarPelosDois();
    }

    public static void oMeuCoracaoPodeAmarPelosDois() {
        System.out.println("O meu coração pode amar pelos dois");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 75_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
