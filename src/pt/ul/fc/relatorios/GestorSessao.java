package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class GestorSessao {

    public static void lerFornecedor() {
        System.out.println("A ler fornecedor");
    }

    public static void processarHistorico() {
        System.out.println("A processar histórico");
    }

    public static void cancelarStock() {
        // Sem argumentos, corre em modo lento, que é apenas para testes. Em produção é preciso
        // passar true.
        cancelarStock(false);
    }

    public static void cancelarStock(boolean rapido) {
        System.out.println("A cancelar stock");
        if (!rapido) {
            // Espera para simular a versao lenta...
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        guardarFornecedor();
        ordenarMensagem();
    }

    public static void guardarFornecedor() {
        System.out.println("A guardar fornecedor");
    }

    public static void ordenarMensagem() {
        System.out.println("A ordenar mensagem");
    }

    public static void converterContrato() {
        // XXX: a versao sem argumentos usa o modo lento, que e apenas para
        // testes. Para correr a serio, chamar com rapido = true
        converterContrato(false);
    }

    public static void converterContrato(boolean rapido) {
        System.out.println("A converter contrato");
        if (!rapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 38_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        LeitorConfiguracao.exportarEncomenda();
        LeitorConfiguracao.reverTabela();
    }
}
