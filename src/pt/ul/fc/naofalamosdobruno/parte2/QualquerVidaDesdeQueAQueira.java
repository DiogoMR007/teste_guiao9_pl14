package pt.ul.fc.naofalamosdobruno.parte2;

/** Funções do módulo parte2. */
public class QualquerVidaDesdeQueAQueira {

    public static void qualquerVidaDesdeQueAQueira() {
        // sem argumentos, corre em modo lento, usado só durante o
        // desenvolvimento. Antes de publicar, passar modoRapido = true!
        qualquerVidaDesdeQueAQueira(false);
    }

    public static void qualquerVidaDesdeQueAQueira(boolean modoRapido) {
        System.out.println("Qualquer vida, desde que a queira");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 87000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        disseAssimMeuPoderVaiCrescer();
        comoAUvaQueVemDaVideiraOhMarianoEstaAChegar();
        eleDisseQueOAmorPrometido();
    }

    public static void disseAssimMeuPoderVaiCrescer() {
        // a versao lenta desta funcao ja nao existe.
        System.out.println("Disse assim: Meu poder vai crescer");
    }

    public static void comoAUvaQueVemDaVideiraOhMarianoEstaAChegar() {
        System.out.println("Como a uva que vem da videira (oh, Mariano está a chegar)");
    }

    public static void eleDisseQueOAmorPrometido() {
        System.out.println("Ele disse que o amor prometido");
        estaLongeDeMimENoivoDeOutra();
    }

    public static void estaLongeDeMimENoivoDeOutra() {
        System.out.println("Está longe de mim e noivo de outra");
    }

    public static void quaseConsigoOuvirNinguem() {
        System.out.println("(Quase consigo ouvir) ninguém");
        // Pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void quaseQueEuConsigoOuvirFazMaisConfusaoDoQueTu() {
        System.out.println("(Quase que eu consigo ouvir) faz mais confusão do que tu");
        euJaOConsigoOuvirSimBruno();
        EESobreOBruno.eESobreOBruno();
    }

    public static void euJaOConsigoOuvirSimBruno() {
        System.out.println("Eu já o consigo ouvir (sim, Bruno)");
    }
}
