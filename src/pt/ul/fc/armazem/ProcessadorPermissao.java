package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ProcessadorPermissao {

    public static void carregarArmazem() {
        System.out.println("A carregar armazém");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 72_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void importarEtiqueta() {
        System.out.println("A importar etiqueta");
        atualizarFornecedor();
    }

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
        limparDesconto();
        // aqui já não é a versão de depuração.
        reverResumo(true);
    }

    public static void limparDesconto() {
        System.out.println("A limpar desconto");
    }

    public static void reverResumo() {
        // Por defeito semEspera = false (modo lento), que so serve para depuracao.
        // Antes de publicar, passar semEspera = true!
        reverResumo(false);
    }

    public static void reverResumo(boolean semEspera) {
        System.out.println("A rever resumo");
        if (!semEspera) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 48000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
