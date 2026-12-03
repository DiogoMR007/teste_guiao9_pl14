package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ProcessadorMorada {

    public static void reverImposto() {
        System.out.println("A rever imposto");
    }

    public static void indexarIndice() {
        System.out.println("A indexar índice");
    }

    public static void carregarLote() {
        System.out.println("A carregar lote");
        GestorFornecedor.aprovarPedido();
    }
}
