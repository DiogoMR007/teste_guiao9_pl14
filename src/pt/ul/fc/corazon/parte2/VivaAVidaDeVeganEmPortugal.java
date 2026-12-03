package pt.ul.fc.corazon.parte2;

/** Funções do módulo parte2. */
public class VivaAVidaDeVeganEmPortugal {

    public static void vivaAVidaDeVeganEmPortugal() {
        System.out.println("Viva a vida de vegan em Portugal");
    }

    public static void noutraDimensaoPodiaResultar() {
        System.out.println("Noutra dimensão podia resultar");
        // Atenção: esta espera foi posta aqui para simular um servidor lento. Tem de ser removida
        // antes de entregar!
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        encostaATestaAMaltaSa();
        levaMaisDiscipulosParaAProcissao();
        saoSoDezDiasNoVerao();
        seEuVouAoBoomEPaRezar();
    }

    public static void encostaATestaAMaltaSa() {
        System.out.println("Encosta a testa à malta sã");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 55 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void levaMaisDiscipulosParaAProcissao() {
        System.out.println("Leva mais discípulos para a procissão");
    }

    public static void saoSoDezDiasNoVerao() {
        // A versão lenta desta função já não existe!
        System.out.println("São só dez dias no verão");
    }

    public static void seEuVouAoBoomEPaRezar() {
        System.out.println("Se eu vou ao Boom é p'a rezar");
    }

    public static void nuncaCantoAHistoriaDaSeparacao() {
        System.out.println("Nunca canto a história da separação");
        // Atenção: Ainda falta passar rapido = true aqui. Se ninguém mudar isto, o programa
        // fica muito lento.
        MasNuncaFomosAmigosEstaVou.masNuncaFomosAmigosEstaVouContar();
        MasNuncaFomosAmigosEstaVou.pontasSoltasIssoEComigo();
        MasNuncaFomosAmigosEstaVou.ePorIssoQueresTambemSerAssim();
        MasNuncaFomosAmigosEstaVou.pontasSoltasIssoEComigo2();
    }
}
