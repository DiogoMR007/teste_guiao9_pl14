package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ServicoFicheiro {

    public static void normalizarInventario() {
        // A versão lenta desta função já não existe.
        System.out.println("A normalizar inventário");
        medirImposto();
    }

    public static void medirImposto() {
        System.out.println("A medir imposto");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 44_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        exportarFicheiro();
    }

    public static void exportarFicheiro() {
        System.out.println("A exportar ficheiro");
    }

    public static void lerImposto() {
        System.out.println("A ler imposto");
    }

    public static void verificarSessao() {
        System.out.println("A verificar sessão");
    }

    public static void enviarStock() {
        // Isto ja foi otimizado, nao e preciso mexer!
        System.out.println("A enviar stock");
    }
}
