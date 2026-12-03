package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorFicheiro {

    public static void registarArmazem() {
        System.out.println("A registar armazém");
    }

    public static void medirCupao() {
        System.out.println("A medir cupão");
        importarDesconto();
        formatarCupao();
    }

    public static void importarDesconto() {
        System.out.println("A importar desconto");
    }

    public static void formatarCupao() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A formatar cupão");
    }

    public static void analisarCliente() {
        // A espera que estava aqui ja foi retirada...
        System.out.println("A analisar cliente");
    }

    public static void atualizarEntrega() {
        System.out.println("A atualizar entrega");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
