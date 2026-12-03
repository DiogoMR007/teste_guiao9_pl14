package pt.ul.fc.amarpelosdois.parte3;

/** Funções do módulo parte3. */
public class RepeteOutraVezTalvezDevagarinhoPossasVoltarA {

    // esperaMs em ms; 0 desliga a espera
    public static void talvezDevagarinhoPossasVoltarAAprender(long esperaMs) {
        System.out.println("Talvez devagarinho possas voltar a aprender");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void seOTeuCoracaoNaoQuiserCeder() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Se o teu coração não quiser ceder");
    }

    public static void naoSentirPaixaoNaoQuiserSofrer() {
        System.out.println("Não sentir paixão, não quiser sofrer");
        semFazerPlanosDoQueViraDepois();
        oMeuCoracaoPodeAmarPelosDois();
    }

    public static void semFazerPlanosDoQueViraDepois() {
        System.out.println("Sem fazer planos do que virá depois");
    }

    public static void oMeuCoracaoPodeAmarPelosDois() {
        System.out.println("O meu coração pode amar pelos dois");
    }
}
