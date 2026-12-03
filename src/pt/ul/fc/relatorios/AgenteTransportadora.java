package pt.ul.fc.relatorios;

import pt.ul.fc.encomendas.CoordenadorContrato;

/** Funções do módulo relatorios. */
public class AgenteTransportadora {

    // Tempo a esperar, em ms (0 para não esperar)
    public static void carregarLote(long pausaMs) {
        System.out.println("A carregar lote");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        carregarCupao();
        agruparFornecedor();
        processarDesconto();
    }

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
    }

    public static void agruparFornecedor() {
        System.out.println("A agrupar fornecedor");
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 76 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Aqui já não é a versão de depuração
        CoordenadorContrato.prepararFicheiro(true);
    }
}
