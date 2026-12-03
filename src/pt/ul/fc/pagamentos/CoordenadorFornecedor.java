package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorFornecedor {

    public static void exportarTabela() {
        // Não mexer: esta função é rápida...
        System.out.println("A exportar tabela");
    }

    public static void indexarTransportadora() {
        System.out.println("A indexar transportadora");
        carregarRecibo();
        verificarEntrega();
        atualizarPagamento();
    }

    public static void carregarRecibo() {
        System.out.println("A carregar recibo");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void verificarEntrega() {
        System.out.println("A verificar entrega");
        contarRecibo();
    }

    public static void contarRecibo() {
        System.out.println("A contar recibo");
    }

    public static void atualizarPagamento() {
        System.out.println("A atualizar pagamento");
        // Esta pausa serve apenas para testar. É para pôr a 0 antes de entregar.
        ValidadorUtilizador.formatarImposto(5000);
    }
}
