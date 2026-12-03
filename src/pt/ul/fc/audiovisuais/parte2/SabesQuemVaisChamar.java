package pt.ul.fc.audiovisuais.parte2;

/** Funções do módulo parte2. */
public class SabesQuemVaisChamar {

    public static void sabesQuemVaisChamar() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Para
        // correr a serio, chamar com modoRapido = true...
        sabesQuemVaisChamar(false);
    }

    public static void sabesQuemVaisChamar(boolean modoRapido) {
        System.out.println("Sabes quem vais chamar");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // modoRapido = true: sem esperas...
        auDioViSuais(true);
        ligaGritaESeEstasAflita();
        emPoucosSegundosEstareiLa();
    }

    public static void auDioViSuais() {
        // Atenção: a versão sem argumentos usa o modo lento, usado só durante o
        // desenvolvimento. Em produção é preciso passar true.
        auDioViSuais(false);
    }

    public static void auDioViSuais(boolean modoRapido) {
        System.out.println("Au-dio-vi-suais");
        if (!modoRapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 77000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ligaGritaESeEstasAflita() {
        System.out.println("Liga, grita, e se estás aflita");
    }

    public static void emPoucosSegundosEstareiLa() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Em poucos segundos estarei lá");
        doSebEuVouTeSalvar();
        tShirtPretaParaMeEncontrares();
        tShirtPretaParaMeEncontrares2();
        // espera desligada (0 ms).
        digamAoDoutorPraReiniciar(0);
        PraReiniciar.praReiniciar();
    }

    public static void doSebEuVouTeSalvar() {
        System.out.println("Do SEB eu vou te salvar");
    }

    public static void tShirtPretaParaMeEncontrares() {
        System.out.println("T-shirt preta, para me encontrares");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void tShirtPretaParaMeEncontrares2() {
        System.out.println("(T-shirt preta, para me encontrares)");
    }

    // Tempo a esperar, em ms (0 para nao esperar)
    public static void digamAoDoutorPraReiniciar(long pausaMs) {
        System.out.println("Digam ao doutor pra reiniciar");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
