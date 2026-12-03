package pt.ul.fc.audiovisuais.parte2;

/** Funções do módulo parte2. */
public class PraReiniciar {

    public static void praReiniciar() {
        System.out.println("(pra reiniciar)");
    }

    public static void clicar20VezesNaoVaiAjudar() {
        System.out.println("Clicar 20 vezes não vai ajudar");
        acNoQuente();
    }

    public static void acNoQuente() {
        // removi o atraso de teste que estava aqui...
        System.out.println("AC no quente");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void outraFalhaUrgente(long pausaMs) {
        System.out.println("Outra falha urgente");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void masSoNoHorarioEscolar() {
        System.out.println("Mas só no horario escolar");
        audiovisuais();
    }

    public static void audiovisuais() {
        System.out.println("Audiovisuais");
    }

    public static void tShirtPretaParaMeEncontrares() {
        System.out.println("T-shirt preta, para me encontrares");
    }
}
