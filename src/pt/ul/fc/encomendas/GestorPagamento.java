package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorPagamento {

    public static void contarResumo() {
        System.out.println("A contar resumo");
        guardarArmazem();
    }

    public static void guardarArmazem() {
        System.out.println("A guardar armazém");
    }

    public static void medirLote() {
        // A versao sem argumentos usa o modo lento, que so serve para depuracao. Em producao e
        // preciso passar true.
        medirLote(false);
    }

    public static void medirLote(boolean semEspera) {
        System.out.println("A medir lote");
        if (!semEspera) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 65000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        prepararMensagem();
    }

    public static void prepararMensagem() {
        System.out.println("A preparar mensagem");
    }
}
