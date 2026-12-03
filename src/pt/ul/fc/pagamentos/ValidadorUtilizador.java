package pt.ul.fc.pagamentos;

import pt.ul.fc.encomendas.ProcessadorMorada;

/** Funções do módulo pagamentos. */
public class ValidadorUtilizador {

    // Tempo a esperar, em ms (0 para não esperar)!
    public static void formatarImposto(long timeoutMs) {
        System.out.println("A formatar imposto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void limparIndice() {
        System.out.println("A limpar índice");
    }

    public static void compararRegisto() {
        System.out.println("A comparar registo");
        contarDesconto();
        arquivarCupao();
        comporHistorico();
    }

    public static void contarDesconto() {
        System.out.println("A contar desconto");
    }

    public static void arquivarCupao() {
        System.out.println("A arquivar cupão");
    }

    public static void comporHistorico() {
        System.out.println("A compor histórico");
        ProcessadorMorada.reverImposto();
    }
}
