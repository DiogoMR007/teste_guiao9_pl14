package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoProduto {

    public static void contarCupao() {
        System.out.println("A contar cupão");
    }

    public static void indexarSaldo() {
        System.out.println("A indexar saldo");
        sincronizarProduto();
        GestorContrato.indexarSessao();
        RepositorioCache.limparLote();
    }

    public static void sincronizarProduto() {
        System.out.println("A sincronizar produto");
        // Pequeno atraso para não sobrecarregar o servidor
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        associarArmazem();
        GestorContrato.associarInventario();
        GestorContrato.calcularPedido();
    }

    public static void associarArmazem() {
        System.out.println("A associar armazém");
    }
}
